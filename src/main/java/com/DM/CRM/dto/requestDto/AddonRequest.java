package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.AddonBillingType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Body of POST and PUT /addons. price is in INR, before GST. active empty means active on create
 * and unchanged on update. A new price only affects invoices made after the change.
 */
public record AddonRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @NotNull @DecimalMin(value = "1.00", message = "must be at least 1") @Digits(integer = 10, fraction = 2) BigDecimal price,
        @NotNull AddonBillingType billingType,
        @NotNull @DecimalMin("0.00") @DecimalMax("28.00") @Digits(integer = 3, fraction = 2) BigDecimal gstPercent,
        Boolean active) {
}
