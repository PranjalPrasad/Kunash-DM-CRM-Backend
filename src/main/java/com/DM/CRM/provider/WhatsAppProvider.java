package com.DM.CRM.provider;

/** Sends one approved WhatsApp template message. app.provider.whatsapp = mock or cloud. */
public interface WhatsAppProvider {

    void sendTemplate(String toPhone, String templateName, String bodyText);

    void ping();
}
