package com.DM.CRM.sender;

import com.DM.CRM.enums.NotificationType;

/**
 * One delivery channel. Channel keys match the settings screen: "app", "email", "wa".
 * Step 7 has only InAppSender. In Step 11 add EmailSender and WhatsAppSender (they call the provider
 * interfaces) and let supports() read the per-event channel table saved by the Settings module.
 */
public interface NotificationChannelSender {

    String IN_APP = "app";
    String EMAIL = "email";
    String WHATSAPP = "wa";

    String channelKey();

    /** False when this channel is switched off for this event type. */
    boolean supports(NotificationType type);

    void send(NotificationMessage message);
}
