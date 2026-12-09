package com.DM.CRM.provider.live;

import com.DM.CRM.exception.NotConfiguredException;
import com.DM.CRM.provider.EmailProvider;
import com.DM.CRM.provider.dto.EmailMessage;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Real email (Brevo API). Empty until the client gives the API key. */
@Component
@ConditionalOnProperty(name = "app.provider.email", havingValue = "brevo")
public class BrevoEmailProvider implements EmailProvider {

    @Override
    public void send(EmailMessage message) {
        throw new NotConfiguredException("BrevoEmailProvider.send is not finished yet");
    }

    @Override
    public void ping() {
        throw new NotConfiguredException("Email API key is missing (BREVO_KEY)");
    }
}
