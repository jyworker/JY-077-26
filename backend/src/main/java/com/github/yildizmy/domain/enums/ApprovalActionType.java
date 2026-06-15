package com.github.yildizmy.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ApprovalActionType {

    ADD_FUNDS("Add Funds"),
    WITHDRAW_FUNDS("Withdraw Funds");

    private String label;
}
