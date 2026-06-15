package com.github.yildizmy.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalStatus {

    PENDING("Pending"),
    AUTO_APPROVED("Auto Approved"),
    FIRST_APPROVED("First Approved"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    CANCELLED("Cancelled"),
    EXPIRED("Expired");

    private String label;
}
