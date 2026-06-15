package com.github.yildizmy.dto.response;

import com.github.yildizmy.domain.enums.ApprovalActionType;
import com.github.yildizmy.domain.enums.ApprovalStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class ApprovalRequestResponse {

    private Long id;
    private UUID referenceNumber;
    private ApprovalActionType actionType;
    private BigDecimal amount;
    private String description;
    private String fromWalletIban;
    private String toWalletIban;
    private ApprovalStatus status;
    private Long requesterId;
    private String requesterName;
    private Long firstApproverId;
    private String firstApproverName;
    private Long secondApproverId;
    private String secondApproverName;
    private Instant createdAt;
    private Instant firstApprovedAt;
    private Instant secondApprovedAt;
    private Instant completedAt;
    private Instant expiresAt;
    private String rejectionReason;
}
