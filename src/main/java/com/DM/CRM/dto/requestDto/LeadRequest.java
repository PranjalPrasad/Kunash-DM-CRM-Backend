package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Body of POST /leads (a lead typed in by hand). At least a phone number or an email is needed.
 * ownerUserId empty: the client's manager gets it (else the signed-in Owner).
 */
public record LeadRequest(
        @NotNull Long clientId,
        Long campaignId,
        @NotBlank @Size(max = 150) String name,
        @Size(max = 25) String phone,
        @Size(max = 150) String email,
        @Size(max = 100) String city,
        Long ownerUserId,
        @Size(max = 500) String notes) {
}
