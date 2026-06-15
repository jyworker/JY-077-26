package com.github.yildizmy.dto.request;

import com.github.yildizmy.domain.enums.ApprovalActionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalRequestRequest {

    @NotNull(message = "{validation.field.amount.required}")
    private BigDecimal amount;

    @Size(max = 50, message = "{validation.field.description.length}")
    private String description;

    @NotNull(message = "{validation.approval.action.required}")
    private ApprovalActionType actionType;

    @NotBlank(message = "{validation.iban.required}")
    private String walletIban;

    @NotNull(message = "{validation.field.user.required}")
    private Long requesterId;
}
