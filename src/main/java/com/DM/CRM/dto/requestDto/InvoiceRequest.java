package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.InvoiceDocType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Body of POST /invoices: a tax invoice (starts as Draft) or a proforma, typed by hand.
 * dueDate empty = issue date + the default due days. tdsPercent is cut on the subtotal, before GST.
 */
public record InvoiceRequest(
        @NotNull Long clientId,
        @NotNull InvoiceDocType docType,
        @NotNull LocalDate issueDate,
        LocalDate dueDate,
        LocalDate periodFrom,
        LocalDate periodTo,
        @DecimalMin("0.00") @DecimalMax("100.00") @Digits(integer = 3, fraction = 2) BigDecimal tdsPercent,
        @Size(max = 500) String notes,
        @NotEmpty @Size(max = 50) @Valid List<InvoiceItemRequest> items) {
}