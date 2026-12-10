package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotNull;

/** Body of PATCH /leads/{id}/owner. */
public record LeadOwnerRequest(@NotNull Long ownerUserId) {
}
