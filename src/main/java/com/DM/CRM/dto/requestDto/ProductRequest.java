package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.ProductType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Create a product (with its first price). Later price changes go through PUT /products/{id}/price.
 * offerPrice null or 0 = no offer. offerPrice cannot be above regularPrice.
 */
public record ProductRequest(
        Long categoryId,
        @NotBlank @Size(max = 150) String name,
        @NotNull ProductType type,
        @Size(max = 40) String unit,
        @Size(max = 1000) String description,
        @NotNull @DecimalMin(value = "0.01") @Digits(integer = 10, fraction = 2) BigDecimal regularPrice,
        @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal offerPrice) {
}