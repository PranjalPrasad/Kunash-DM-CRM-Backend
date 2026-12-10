package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

/** Body of POST /plans. The prices start today. Prices are in INR, before GST. */
public record PlanRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @Size(max = 20) List<@NotBlank @Size(max = 120) String> features,
        @NotNull @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal monthlyPrice,
        @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal setupFee,
        @NotNull @DecimalMin("0.00") @DecimalMax("28.00") @Digits(integer = 3, fraction = 2) BigDecimal gstPercent) {
}
