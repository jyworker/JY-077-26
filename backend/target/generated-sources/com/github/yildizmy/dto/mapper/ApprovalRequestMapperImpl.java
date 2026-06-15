package com.github.yildizmy.dto.mapper;

import com.github.yildizmy.domain.entity.ApprovalRequest;
import com.github.yildizmy.domain.entity.User;
import com.github.yildizmy.dto.request.ApprovalRequestRequest;
import com.github.yildizmy.dto.response.ApprovalRequestResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-15T21:44:00+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ApprovalRequestMapperImpl extends ApprovalRequestMapper {

    @Override
    public ApprovalRequest toEntity(ApprovalRequestRequest dto) {
        if ( dto == null ) {
            return null;
        }

        ApprovalRequest approvalRequest = new ApprovalRequest();

        approvalRequest.setActionType( dto.getActionType() );
        approvalRequest.setAmount( dto.getAmount() );
        approvalRequest.setDescription( dto.getDescription() );

        approvalRequest.setReferenceNumber( java.util.UUID.randomUUID() );
        approvalRequest.setStatus( com.github.yildizmy.domain.enums.ApprovalStatus.PENDING );
        approvalRequest.setCreatedAt( java.time.Instant.now() );

        setEntityFields( approvalRequest, dto );

        return approvalRequest;
    }

    @Override
    public ApprovalRequestResponse toResponse(ApprovalRequest entity) {
        if ( entity == null ) {
            return null;
        }

        ApprovalRequestResponse approvalRequestResponse = new ApprovalRequestResponse();

        approvalRequestResponse.setRequesterId( entityRequesterId( entity ) );
        approvalRequestResponse.setFirstApproverId( entityFirstApproverId( entity ) );
        approvalRequestResponse.setSecondApproverId( entitySecondApproverId( entity ) );
        approvalRequestResponse.setId( entity.getId() );
        approvalRequestResponse.setReferenceNumber( entity.getReferenceNumber() );
        approvalRequestResponse.setActionType( entity.getActionType() );
        approvalRequestResponse.setAmount( entity.getAmount() );
        approvalRequestResponse.setDescription( entity.getDescription() );
        approvalRequestResponse.setFromWalletIban( entity.getFromWalletIban() );
        approvalRequestResponse.setToWalletIban( entity.getToWalletIban() );
        approvalRequestResponse.setStatus( entity.getStatus() );
        approvalRequestResponse.setCreatedAt( entity.getCreatedAt() );
        approvalRequestResponse.setFirstApprovedAt( entity.getFirstApprovedAt() );
        approvalRequestResponse.setSecondApprovedAt( entity.getSecondApprovedAt() );
        approvalRequestResponse.setCompletedAt( entity.getCompletedAt() );
        approvalRequestResponse.setExpiresAt( entity.getExpiresAt() );
        approvalRequestResponse.setRejectionReason( entity.getRejectionReason() );

        approvalRequestResponse.setRequesterName( getUserFullName(entity.getRequester()) );
        approvalRequestResponse.setFirstApproverName( getUserFullName(entity.getFirstApprover()) );
        approvalRequestResponse.setSecondApproverName( getUserFullName(entity.getSecondApprover()) );

        return approvalRequestResponse;
    }

    private Long entityRequesterId(ApprovalRequest approvalRequest) {
        if ( approvalRequest == null ) {
            return null;
        }
        User requester = approvalRequest.getRequester();
        if ( requester == null ) {
            return null;
        }
        Long id = requester.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entityFirstApproverId(ApprovalRequest approvalRequest) {
        if ( approvalRequest == null ) {
            return null;
        }
        User firstApprover = approvalRequest.getFirstApprover();
        if ( firstApprover == null ) {
            return null;
        }
        Long id = firstApprover.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long entitySecondApproverId(ApprovalRequest approvalRequest) {
        if ( approvalRequest == null ) {
            return null;
        }
        User secondApprover = approvalRequest.getSecondApprover();
        if ( secondApprover == null ) {
            return null;
        }
        Long id = secondApprover.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
