package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.ProductType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Edit product details. There is no price here on purpose: a price can only change through
 * PUT /products/{id}/price, so a live ad can never be changed silently.
 */
public record ProductUpdateRequest(
        Long categoryId,
        @NotBlank @Size(max = 150) String name,
        @NotNull ProductType type,
        @Size(max = 40) String unit,
        @Size(max = 1000) String description) {
}
