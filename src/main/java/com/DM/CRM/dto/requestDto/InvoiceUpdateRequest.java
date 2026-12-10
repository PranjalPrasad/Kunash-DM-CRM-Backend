package com.DM.CRM.dto.requestDto;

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
 * Body of PUT /invoices/{id}. Only a Draft invoice or an open Proforma can be edited.
 * The client and the type never change. The lines are replaced by the list sent here.
 */
public record InvoiceUpdateRequest(
        @NotNull LocalDate issueDate,
        LocalDate dueDate,
        LocalDate periodFrom,
        LocalDate periodTo,
        @DecimalMin("0.00") @DecimalMax("100.00") @Digits(integer = 3, fraction = 2) BigDecimal tdsPercent,
        @Size(max = 500) String notes,
        @NotEmpty @Size(max = 50) @Valid List<InvoiceItemRequest> items) {
}