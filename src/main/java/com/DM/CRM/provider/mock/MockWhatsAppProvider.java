package com.DM.CRM.provider.mock;

import com.DM.CRM.provider.WhatsAppProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.provider.whatsapp", havingValue = "mock", matchIfMissing = true)
public class MockWhatsAppProvider implements WhatsAppProvider {

    private static final Logger log = LoggerFactory.getLogger(MockWhatsAppProvider.class);

    @Override
    public void sendTemplate(String toPhone, String templateName, String bodyText) {
        log.info("[MOCK WHATSAPP] to={} template={}", toPhone, templateName);
    }

    @Override
    public void ping() {
        // always fine
    }
}
