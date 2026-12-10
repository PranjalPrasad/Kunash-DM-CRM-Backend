package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.PaymentMode;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/** online = true for a payment that came through Razorpay (reference is then the Razorpay payment id). */
public record PaymentResponse(
        Long id,
        Long invoiceId,
        BigDecimal amount,
        PaymentMode mode,
        String modeLabel,
        LocalDate paidOn,
        String reference,
        String notes,
        boolean online,
        Instant createdAt) {
}