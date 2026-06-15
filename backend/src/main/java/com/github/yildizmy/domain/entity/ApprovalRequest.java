package com.github.yildizmy.domain.entity;

import com.github.yildizmy.domain.enums.ApprovalActionType;
import com.github.yildizmy.domain.enums.ApprovalStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@EqualsAndHashCode(of = {"referenceNumber"})
@Table(name = "approval_request")
public class ApprovalRequest {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "approval_request_seq_gen"
    )
    @SequenceGenerator(
            name = "approval_request_seq_gen",
            sequenceName = "approval_request_seq",
            allocationSize = 1
    )
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID referenceNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ApprovalActionType actionType;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(length = 50)
    private String description;

    @Column(length = 34)
    private String fromWalletIban;

    @Column(length = 34)
    private String toWalletIban;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ApprovalStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requester_id", referencedColumnName = "id", nullable = false)
    private User requester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "first_approver_id", referencedColumnName = "id")
    private User firstApprover;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "second_approver_id", referencedColumnName = "id")
    private User secondApprover;

    @Column(nullable = false)
    private Instant createdAt;

    private Instant firstApprovedAt;

    private Instant secondApprovedAt;

    private Instant completedAt;

    @Column(nullable = false)
    private Instant expiresAt;

    private String rejectionReason;
}
