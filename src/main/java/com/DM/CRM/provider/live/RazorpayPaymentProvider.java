package com.DM.CRM.provider.live;

import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.PaymentProvider;
import com.DM.CRM.provider.dto.PaymentLinkResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Real Razorpay. Empty until Key ID, key secret and webhook secret are given. */
@Component
@ConditionalOnProperty(name = "app.provider.payment", havingValue = "razorpay")
public class RazorpayPaymentProvider implements PaymentProvider {

    @Override
    public PaymentLinkResult createLink(String invoiceNumber, BigDecimal amount, String customerName, String customerPhone) {
        throw new NotConfiguredException("RazorpayPaymentProvider.createLink is not finished yet");
    }

    @Override
    public boolean verifyWebhookSignature(String rawBody, String signatureHeader) {
        return false;
    }

    @Override
    public void ping() {
        throw new NotConfiguredException("Razorpay keys are missing (RAZORPAY_KEY_ID, RAZORPAY_SECRET)");
    }
}
