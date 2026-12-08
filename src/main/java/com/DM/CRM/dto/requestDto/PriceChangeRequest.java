package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Body of PUT /products/{id}/price. Send the full new prices (not the difference).
 * offerPrice null or 0 = remove the offer. reason is required and goes to history and audit.
 */
public record PriceChangeRequest(
        @NotNull @DecimalMin(value = "0.01") @Digits(integer = 10, fraction = 2) BigDecimal regularPrice,
        @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal offerPrice,
        @NotBlank @Size(max = 300) String reason) {
}
