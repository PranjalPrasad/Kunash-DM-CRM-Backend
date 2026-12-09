package com.DM.CRM.provider.mock;

import com.DM.CRM.provider.EmailProvider;
import com.DM.CRM.provider.dto.EmailMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** Does not send anything. Prints the email to the log so notification flows can be tested. */
@Component
@ConditionalOnProperty(name = "app.provider.email", havingValue = "log", matchIfMissing = true)
public class LogEmailProvider implements EmailProvider {

    private static final Logger log = LoggerFactory.getLogger(LogEmailProvider.class);

    @Override
    public void send(EmailMessage message) {
        log.info("[MOCK EMAIL] to={} subject={}", message.to(), message.subject());
    }

    @Override
    public void ping() {
        // always fine
    }
}
