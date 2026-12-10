package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.InvoiceDocType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Body of POST /invoices/generate: builds the lines from the client's plan.
 * The billing period runs from periodFrom for one month. Prices are the plan prices on periodFrom.
 * includeSetupFee adds the one-time setup fee (refused if it was billed before or is waived).
 * issueDate empty = today. dueDate empty = issue date + the default due days.
 */
public record InvoiceGenerateRequest(
        @NotNull Long clientId,
        @NotNull InvoiceDocType docType,
        @NotNull LocalDate periodFrom,
        LocalDate issueDate,
        LocalDate dueDate,
        boolean includeSetupFee,
        @DecimalMin("0.00") @DecimalMax("100.00") @Digits(integer = 3, fraction = 2) BigDecimal tdsPercent,
        @Size(max = 500) String notes) {
}