package com.DM.CRM.provider;

import com.DM.CRM.provider.dto.PaymentLinkResult;

import java.math.BigDecimal;

/** Online payment link for invoices. app.provider.payment = mock or razorpay. Used from Step 14. */
public interface PaymentProvider {

    PaymentLinkResult createLink(String invoiceNumber, BigDecimal amount, String customerName, String customerPhone);

    boolean verifyWebhookSignature(String rawBody, String signatureHeader);

    void ping();
}
