package com.github.yildizmy.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalActionRequest {

    @NotNull(message = "{validation.approval.request.required}")
    private UUID referenceNumber;

    @NotNull(message = "{validation.field.user.required}")
    private Long approverId;

    @Size(max = 255, message = "{validation.approval.reason.length}")
    private String rejectionReason;
}
