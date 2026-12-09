package com.DM.CRM.provider.live;

import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.WhatsAppProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Real WhatsApp Business Cloud API. Empty until phone number id, token and templates are approved. */
@Component
@ConditionalOnProperty(name = "app.provider.whatsapp", havingValue = "cloud")
public class CloudWhatsAppProvider implements WhatsAppProvider {

    @Override
    public void sendTemplate(String toPhone, String templateName, String bodyText) {
        throw new NotConfiguredException("CloudWhatsAppProvider.sendTemplate is not finished yet");
    }

    @Override
    public void ping() {
        throw new NotConfiguredException("WhatsApp keys are missing (WA_PHONE_ID, WA_TOKEN)");
    }
}
