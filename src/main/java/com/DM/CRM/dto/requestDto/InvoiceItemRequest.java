package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.InvoiceItemKind;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * One invoice line. unitPrice is before GST. kind is optional (CUSTOM when empty).
 * sacCode is the GST service code, the agency default is used when empty.
 */
public record InvoiceItemRequest(
        InvoiceItemKind kind,
        @NotBlank @Size(max = 255) String description,
        @Size(max = 10) String sacCode,
        @NotNull @DecimalMin(value = "0.01", message = "must be more than 0") @Digits(integer = 8, fraction = 2) BigDecimal quantity,
        @NotNull @DecimalMin(value = "0.00") @Digits(integer = 10, fraction = 2) BigDecimal unitPrice,
        @NotNull @DecimalMin("0.00") @DecimalMax("100.00") @Digits(integer = 3, fraction = 2) BigDecimal gstPercent) {
}