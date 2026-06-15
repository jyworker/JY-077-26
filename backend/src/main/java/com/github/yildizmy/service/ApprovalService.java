package com.github.yildizmy.service;

import com.github.yildizmy.config.ApprovalProperties;
import com.github.yildizmy.config.MessageSourceConfig;
import com.github.yildizmy.domain.entity.ApprovalRequest;
import com.github.yildizmy.domain.entity.Transaction;
import com.github.yildizmy.domain.entity.User;
import com.github.yildizmy.domain.entity.Wallet;
import com.github.yildizmy.domain.enums.ApprovalActionType;
import com.github.yildizmy.domain.enums.ApprovalStatus;
import com.github.yildizmy.domain.enums.Status;
import com.github.yildizmy.dto.mapper.ApprovalRequestMapper;
import com.github.yildizmy.dto.request.ApprovalActionRequest;
import com.github.yildizmy.dto.request.ApprovalRequestRequest;
import com.github.yildizmy.dto.request.TransactionRequest;
import com.github.yildizmy.dto.response.ApprovalRequestResponse;
import com.github.yildizmy.dto.response.CommandResponse;
import com.github.yildizmy.exception.InsufficientFundsException;
import com.github.yildizmy.exception.NoSuchElementFoundException;
import com.github.yildizmy.repository.ApprovalRequestRepository;
import com.github.yildizmy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import static com.github.yildizmy.common.MessageKeys.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalService {

    private final MessageSourceConfig messageConfig;
    private final ApprovalProperties approvalProperties;
    private final ApprovalRequestRepository approvalRequestRepository;
    private final ApprovalRequestMapper approvalRequestMapper;
    private final UserRepository userRepository;
    private final WalletService walletService;
    private final TransactionService transactionService;
    private final TypeService typeService;

    @Transactional(readOnly = true)
    public ApprovalRequestResponse findById(long id) {
        return approvalRequestRepository.findById(id)
                .map(approvalRequestMapper::toResponse)
                .orElseThrow(() -> new NoSuchElementFoundException(messageConfig.getMessage(ERROR_APPROVAL_REQUEST_NOT_FOUND)));
    }

    @Transactional(readOnly = true)
    public ApprovalRequestResponse findByReferenceNumber(UUID referenceNumber) {
        return approvalRequestRepository.findByReferenceNumber(referenceNumber)
                .map(approvalRequestMapper::toResponse)
                .orElseThrow(() -> new NoSuchElementFoundException(messageConfig.getMessage(ERROR_APPROVAL_REQUEST_NOT_FOUND)));
    }

    @Transactional(readOnly = true)
    public Page<ApprovalRequestResponse> findAll(Pageable pageable) {
        final Page<ApprovalRequest> requests = approvalRequestRepository.findAll(pageable);
        if (requests.isEmpty()) {
            throw new NoSuchElementFoundException(messageConfig.getMessage(ERROR_NO_RECORDS));
        }
        return requests.map(approvalRequestMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<ApprovalRequestResponse> findByStatus(ApprovalStatus status, Pageable pageable) {
        final Page<ApprovalRequest> requests = approvalRequestRepository.findByStatus(status, pageable);
        if (requests.isEmpty()) {
            throw new NoSuchElementFoundException(messageConfig.getMessage(ERROR_NO_RECORDS));
        }
        return requests.map(approvalRequestMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<ApprovalRequestResponse> findByUserId(Long userId, Pageable pageable) {
        final Page<ApprovalRequest> requests = approvalRequestRepository.findAllByUserId(userId, pageable);
        if (requests.isEmpty()) {
            throw new NoSuchElementFoundException(messageConfig.getMessage(ERROR_NO_RECORDS));
        }
        return requests.map(approvalRequestMapper::toResponse);
    }

    @Transactional
    public CommandResponse create(ApprovalRequestRequest request) {
        if (request.getActionType() == ApprovalActionType.WITHDRAW_FUNDS) {
            final Wallet fromWallet = walletService.getByIban(request.getWalletIban());
            if (fromWallet.getBalance().compareTo(request.getAmount()) < 0) {
                throw new InsufficientFundsException(messageConfig.getMessage(ERROR_INSUFFICIENT_FUNDS));
            }
        }

        final ApprovalRequest approvalRequest = approvalRequestMapper.toEntity(request);
        approvalRequest.setExpiresAt(Instant.now().plus(approvalProperties.getExpirationHours(), ChronoUnit.HOURS));

        if (request.getAmount().compareTo(approvalProperties.getAutoApprovalThreshold()) <= 0) {
            approvalRequest.setStatus(ApprovalStatus.AUTO_APPROVED);
            approvalRequest.setCompletedAt(Instant.now());
            approvalRequestRepository.save(approvalRequest);
            log.info(messageConfig.getMessage(INFO_APPROVAL_AUTO_APPROVED, approvalRequest.getReferenceNumber(), request.getAmount()));
            executeTransaction(approvalRequest, request.getWalletIban());
            return CommandResponse.builder().id(approvalRequest.getId()).build();
        }

        approvalRequestRepository.save(approvalRequest);
        log.info(messageConfig.getMessage(INFO_APPROVAL_REQUEST_CREATED, approvalRequest.getReferenceNumber(), request.getAmount()));
        return CommandResponse.builder().id(approvalRequest.getId()).build();
    }

    @Transactional
    public CommandResponse approve(ApprovalActionRequest request) {
        final ApprovalRequest approvalRequest = getApprovalRequestOrThrow(request.getReferenceNumber());

        validatePendingStatus(approvalRequest);
        checkExpiration(approvalRequest);
        validateApproverNotRequester(approvalRequest, request.getApproverId());

        final User approver = getUserOrThrow(request.getApproverId());
        final Instant now = Instant.now();

        if (approvalRequest.getAmount().compareTo(approvalProperties.getDualApprovalThreshold()) <= 0) {
            approvalRequest.setFirstApprover(approver);
            approvalRequest.setFirstApprovedAt(now);
            approvalRequest.setStatus(ApprovalStatus.APPROVED);
            approvalRequest.setCompletedAt(now);
            approvalRequestRepository.save(approvalRequest);
            log.info(messageConfig.getMessage(INFO_APPROVAL_APPROVED, approvalRequest.getReferenceNumber(), approver.getUsername()));
            executeTransaction(approvalRequest, resolveWalletIban(approvalRequest));
        } else {
            if (approvalRequest.getFirstApprover() == null) {
                approvalRequest.setFirstApprover(approver);
                approvalRequest.setFirstApprovedAt(now);
                approvalRequest.setStatus(ApprovalStatus.FIRST_APPROVED);
                approvalRequestRepository.save(approvalRequest);
                log.info(messageConfig.getMessage(INFO_APPROVAL_FIRST_APPROVED, approvalRequest.getReferenceNumber(), approver.getUsername()));
            } else {
                validateDifferentApprovers(approvalRequest, request.getApproverId());
                approvalRequest.setSecondApprover(approver);
                approvalRequest.setSecondApprovedAt(now);
                approvalRequest.setStatus(ApprovalStatus.APPROVED);
                approvalRequest.setCompletedAt(now);
                approvalRequestRepository.save(approvalRequest);
                log.info(messageConfig.getMessage(INFO_APPROVAL_SECOND_APPROVED, approvalRequest.getReferenceNumber(), approver.getUsername()));
                executeTransaction(approvalRequest, resolveWalletIban(approvalRequest));
            }
        }

        return CommandResponse.builder().id(approvalRequest.getId()).build();
    }

    @Transactional
    public CommandResponse reject(ApprovalActionRequest request) {
        final ApprovalRequest approvalRequest = getApprovalRequestOrThrow(request.getReferenceNumber());

        validatePendingStatus(approvalRequest);
        checkExpiration(approvalRequest);
        validateApproverNotRequester(approvalRequest, request.getApproverId());

        final User approver = getUserOrThrow(request.getApproverId());
        approvalRequest.setFirstApprover(approvalRequest.getFirstApprover() == null ? approver : approvalRequest.getFirstApprover());
        approvalRequest.setStatus(ApprovalStatus.REJECTED);
        approvalRequest.setCompletedAt(Instant.now());
        approvalRequest.setRejectionReason(request.getRejectionReason());
        approvalRequestRepository.save(approvalRequest);
        log.info(messageConfig.getMessage(INFO_APPROVAL_REJECTED, approvalRequest.getReferenceNumber(), approver.getUsername()));
        return CommandResponse.builder().id(approvalRequest.getId()).build();
    }

    @Transactional
    public CommandResponse cancel(UUID referenceNumber, Long requesterId) {
        final ApprovalRequest approvalRequest = getApprovalRequestOrThrow(referenceNumber);

        if (!approvalRequest.getRequester().getId().equals(requesterId)) {
            throw new IllegalArgumentException(messageConfig.getMessage(ERROR_APPROVAL_CANCEL_NOT_AUTHORIZED));
        }

        if (approvalRequest.getStatus() != ApprovalStatus.PENDING && approvalRequest.getStatus() != ApprovalStatus.FIRST_APPROVED) {
            throw new IllegalStateException(messageConfig.getMessage(ERROR_APPROVAL_CANNOT_CANCEL, approvalRequest.getStatus().getLabel()));
        }

        approvalRequest.setStatus(ApprovalStatus.CANCELLED);
        approvalRequest.setCompletedAt(Instant.now());
        approvalRequestRepository.save(approvalRequest);
        log.info(messageConfig.getMessage(INFO_APPROVAL_CANCELLED, approvalRequest.getReferenceNumber()));
        return CommandResponse.builder().id(approvalRequest.getId()).build();
    }

    @Scheduled(fixedRateString = "${app.approval.expiration-check-rate-ms:300000}")
    @Transactional
    public void expirePendingRequests() {
        final List<ApprovalRequest> expiredRequests = approvalRequestRepository.findExpiredPendingRequests(
                ApprovalStatus.PENDING, Instant.now());

        for (ApprovalRequest request : expiredRequests) {
            request.setStatus(ApprovalStatus.EXPIRED);
            request.setCompletedAt(Instant.now());
            approvalRequestRepository.save(request);
            log.info(messageConfig.getMessage(INFO_APPROVAL_EXPIRED, request.getReferenceNumber()));
        }

        final List<ApprovalRequest> expiredFirstApproved = approvalRequestRepository.findExpiredPendingRequests(
                ApprovalStatus.FIRST_APPROVED, Instant.now());

        for (ApprovalRequest request : expiredFirstApproved) {
            request.setStatus(ApprovalStatus.EXPIRED);
            request.setCompletedAt(Instant.now());
            approvalRequestRepository.save(request);
            log.info(messageConfig.getMessage(INFO_APPROVAL_EXPIRED, request.getReferenceNumber()));
        }
    }

    private void executeTransaction(ApprovalRequest approvalRequest, String walletIban) {
        final TransactionRequest transactionRequest = new TransactionRequest();
        transactionRequest.setAmount(approvalRequest.getAmount());
        transactionRequest.setDescription(approvalRequest.getDescription());
        transactionRequest.setStatus(Status.SUCCESS);

        switch (approvalRequest.getActionType()) {
            case ADD_FUNDS -> {
                transactionRequest.setToWalletIban(walletIban);
                transactionRequest.setFromWalletIban(walletIban);
                transactionRequest.setTypeId(4L);
                walletService.addFundsInternal(transactionRequest);
            }
            case WITHDRAW_FUNDS -> {
                transactionRequest.setFromWalletIban(walletIban);
                transactionRequest.setToWalletIban(walletIban);
                transactionRequest.setTypeId(5L);
                walletService.withdrawFundsInternal(transactionRequest);
            }
        }
    }

    private String resolveWalletIban(ApprovalRequest approvalRequest) {
        return approvalRequest.getActionType() == ApprovalActionType.ADD_FUNDS
                ? approvalRequest.getToWalletIban()
                : approvalRequest.getFromWalletIban();
    }

    private ApprovalRequest getApprovalRequestOrThrow(UUID referenceNumber) {
        return approvalRequestRepository.findByReferenceNumber(referenceNumber)
                .orElseThrow(() -> new NoSuchElementFoundException(messageConfig.getMessage(ERROR_APPROVAL_REQUEST_NOT_FOUND)));
    }

    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NoSuchElementFoundException(messageConfig.getMessage(ERROR_NOT_FOUND)));
    }

    private void validatePendingStatus(ApprovalRequest approvalRequest) {
        if (approvalRequest.getStatus() != ApprovalStatus.PENDING && approvalRequest.getStatus() != ApprovalStatus.FIRST_APPROVED) {
            throw new IllegalStateException(messageConfig.getMessage(ERROR_APPROVAL_INVALID_STATUS, approvalRequest.getStatus().getLabel()));
        }
    }

    private void checkExpiration(ApprovalRequest approvalRequest) {
        if (approvalRequest.getExpiresAt().isBefore(Instant.now())) {
            approvalRequest.setStatus(ApprovalStatus.EXPIRED);
            approvalRequest.setCompletedAt(Instant.now());
            approvalRequestRepository.save(approvalRequest);
            throw new IllegalStateException(messageConfig.getMessage(ERROR_APPROVAL_EXPIRED));
        }
    }

    private void validateApproverNotRequester(ApprovalRequest approvalRequest, Long approverId) {
        if (approvalRequest.getRequester().getId().equals(approverId)) {
            throw new IllegalArgumentException(messageConfig.getMessage(ERROR_APPROVAL_SELF_APPROVAL));
        }
    }

    private void validateDifferentApprovers(ApprovalRequest approvalRequest, Long approverId) {
        if (approvalRequest.getFirstApprover() != null && approvalRequest.getFirstApprover().getId().equals(approverId)) {
            throw new IllegalArgumentException(messageConfig.getMessage(ERROR_APPROVAL_DUPLICATE_APPROVER));
        }
    }
}
