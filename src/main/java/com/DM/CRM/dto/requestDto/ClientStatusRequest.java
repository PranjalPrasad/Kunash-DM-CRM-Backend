package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.EntityStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Body of PATCH /clients/{id}/status. Allowed values: ACTIVE, INACTIVE, ARCHIVED.
 */
public record ClientStatusRequest(
        @NotNull EntityStatus status,
        @Size(max = 300) String reason) {
}
