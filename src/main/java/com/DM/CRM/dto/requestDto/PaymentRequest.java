package com.DM.CRM.dto.requestDto;

import com.DM.CRM.enums.PaymentMode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Body of POST /invoices/{id}/payments: money that reached the agency outside Razorpay (bank, UPI, cash, cheque).
 * The amount cannot be more than the balance. paidOn cannot be in the future. Razorpay payments come by webhook only.
 */
public record PaymentRequest(
        @NotNull @DecimalMin(value = "0.01", message = "must be more than 0") @Digits(integer = 10, fraction = 2) BigDecimal amount,
        @NotNull PaymentMode mode,
        @NotNull LocalDate paidOn,
        @Size(max = 100) String reference,
        @Size(max = 500) String notes) {
}