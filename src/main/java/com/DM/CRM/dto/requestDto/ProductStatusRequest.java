package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.EntityStatus;
import jakarta.validation.constraints.NotNull;

/**
 * Body of PATCH /products/{id}/status. Allowed values: ACTIVE, INACTIVE.
 * (Use PATCH /products/{id}/archive to archive.)
 */
public record ProductStatusRequest(@NotNull EntityStatus status) {
}
