package com.DM.CRM.event;

import com.DM.CRM.enums.PaymentMode;

import java.math.BigDecimal;

/**
 * Published after money is booked on an invoice (manual entry or Razorpay webhook), inside the same transaction.
 * PaymentReceivedListener tells the agency team and the client. balanceAfter is 0 when fullyPaid.
 */
public record PaymentReceivedEvent(
        Long invoiceId,
        Long clientId,
        Long paymentId,
        String invoiceNumber,
        BigDecimal amount,
        PaymentMode mode,
        BigDecimal balanceAfter,
        boolean fullyPaid) {
}