package com.github.yildizmy.dto.mapper;

import com.github.yildizmy.domain.entity.ApprovalRequest;
import com.github.yildizmy.domain.entity.User;
import com.github.yildizmy.domain.enums.ApprovalStatus;
import com.github.yildizmy.dto.request.ApprovalRequestRequest;
import com.github.yildizmy.dto.response.ApprovalRequestResponse;
import com.github.yildizmy.repository.UserRepository;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Mapper(componentModel = "spring",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ApprovalRequestMapper {

    private UserRepository userRepository;

    @Autowired
    public void setUserRepository(@Lazy UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "referenceNumber", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "status", expression = "java(com.github.yildizmy.domain.enums.ApprovalStatus.PENDING)")
    @Mapping(target = "createdAt", expression = "java(java.time.Instant.now())")
    @Mapping(target = "expiresAt", ignore = true)
    @Mapping(target = "fromWalletIban", ignore = true)
    @Mapping(target = "toWalletIban", ignore = true)
    @Mapping(target = "requester", ignore = true)
    @Mapping(target = "firstApprover", ignore = true)
    @Mapping(target = "secondApprover", ignore = true)
    @Mapping(target = "firstApprovedAt", ignore = true)
    @Mapping(target = "secondApprovedAt", ignore = true)
    @Mapping(target = "completedAt", ignore = true)
    @Mapping(target = "rejectionReason", ignore = true)
    public abstract ApprovalRequest toEntity(ApprovalRequestRequest dto);

    @Mapping(target = "requesterId", source = "requester.id")
    @Mapping(target = "requesterName", expression = "java(getUserFullName(entity.getRequester()))")
    @Mapping(target = "firstApproverId", source = "firstApprover.id")
    @Mapping(target = "firstApproverName", expression = "java(getUserFullName(entity.getFirstApprover()))")
    @Mapping(target = "secondApproverId", source = "secondApprover.id")
    @Mapping(target = "secondApproverName", expression = "java(getUserFullName(entity.getSecondApprover()))")
    public abstract ApprovalRequestResponse toResponse(ApprovalRequest entity);

    @AfterMapping
    void setEntityFields(@MappingTarget ApprovalRequest entity, ApprovalRequestRequest dto) {
        final User requester = userRepository.findById(dto.getRequesterId())
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + dto.getRequesterId()));
        entity.setRequester(requester);

        switch (dto.getActionType()) {
            case ADD_FUNDS -> entity.setToWalletIban(dto.getWalletIban());
            case WITHDRAW_FUNDS -> entity.setFromWalletIban(dto.getWalletIban());
        }
    }

    protected String getUserFullName(User user) {
        if (user == null) {
            return null;
        }
        return user.getFirstName() + " " + user.getLastName();
    }
}
