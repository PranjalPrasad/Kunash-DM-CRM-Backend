package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body of PUT /leads/{id}. Stage and owner have their own endpoints. */
public record LeadUpdateRequest(
        Long campaignId,
        @NotBlank @Size(max = 150) String name,
        @Size(max = 25) String phone,
        @Size(max = 150) String email,
        @Size(max = 100) String city,
        @Size(max = 500) String notes) {
}
