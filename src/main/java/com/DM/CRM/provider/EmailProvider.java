package com.DM.CRM.provider;

import com.DM.CRM.provider.dto.EmailMessage;

/** Sends one email. app.provider.email = log (prints to log), brevo or smtp. */
public interface EmailProvider {

    void send(EmailMessage message);

    void ping();
}
