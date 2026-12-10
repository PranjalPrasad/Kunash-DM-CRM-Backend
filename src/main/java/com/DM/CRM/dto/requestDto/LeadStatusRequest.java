package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Body of PATCH /leads/{id}/status. lostReason is required when the stage is of kind LOST. */
public record LeadStatusRequest(
        @NotNull Long stageId,
        @Size(max = 200) String lostReason) {
}
