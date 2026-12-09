package com.DM.CRM.provider.mock;

import com.DM.CRM.provider.PaymentProvider;
import com.DM.CRM.provider.dto.PaymentLinkResult;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@ConditionalOnProperty(name = "app.provider.payment", havingValue = "mock", matchIfMissing = true)
public class MockPaymentProvider implements PaymentProvider {

    @Override
    public PaymentLinkResult createLink(String invoiceNumber, BigDecimal amount, String customerName, String customerPhone) {
        String id = "mock_plink_" + UUID.randomUUID();
        return new PaymentLinkResult(id, "https://mock-pay.local/" + id, amount);
    }

    /** Mock mode has no webhook secret. Never use mock mode in production. */
    @Override
    public boolean verifyWebhookSignature(String rawBody, String signatureHeader) {
        return true;
    }

    @Override
    public void ping() {
        // always fine
    }
}
