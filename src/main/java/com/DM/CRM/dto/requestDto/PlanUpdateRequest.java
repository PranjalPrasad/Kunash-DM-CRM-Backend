package com.DM.CRM.dto.requestDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
 * Body of PUT /plans/{id}. price is optional: send it only to schedule a price change.
 * A plan that is made inactive cannot be given to new clients, but current clients keep it.
 */
public record PlanUpdateRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @Size(max = 20) List<@NotBlank @Size(max = 120) String> features,
        boolean active,
        Integer sortOrder,
        @Valid PlanPriceRequest price) {
}
