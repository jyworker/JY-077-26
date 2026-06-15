package com.github.yildizmy.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApprovalCancelRequest {

    @NotNull(message = "{validation.approval.request.required}")
    private UUID referenceNumber;

    @NotNull(message = "{validation.field.user.required}")
    private Long requesterId;
}
