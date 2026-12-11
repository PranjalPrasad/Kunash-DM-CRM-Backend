package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.NotificationPrefsRequest;
import com.DM.CRM.dto.responseDto.NotificationPrefResponse;
import com.DM.CRM.enums.NotificationChannel;
import com.DM.CRM.enums.NotificationType;

import java.util.List;

/**
 * Step 17: the per-event channel table of the Settings screen (in-app, email, WhatsApp).
 */
public interface NotificationPrefService {

    /** Owner only. One line for every NotificationType. */
    List<NotificationPrefResponse> list();

    /** Owner only. Changes only the events that are sent. At least one channel must stay on for each event. */
    List<NotificationPrefResponse> update(NotificationPrefsRequest request);

    /**
     * For the notification senders (no sign-in needed): is this channel on for this event?
     * An event with no saved row is in-app only.
     */
    boolean isEnabled(NotificationType type, NotificationChannel channel);
}
