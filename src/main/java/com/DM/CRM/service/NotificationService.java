package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.NotificationRequest;
import com.DM.CRM.dto.responseDto.NotificationCountResponse;
import com.DM.CRM.dto.responseDto.NotificationResponse;
import com.DM.CRM.dto.responseDto.PageResponse;
import com.DM.CRM.enums.NotificationType;

public interface NotificationService {

    // ---------------------------------------------------------- for the signed-in user (bell icon)

    PageResponse<NotificationResponse> list(boolean unreadOnly, NotificationType type, int page, int size);

    NotificationCountResponse unreadCount();

    NotificationResponse markRead(Long id);

    NotificationCountResponse markAllRead();

    /** Owner only. Sends a GENERAL notification to yourself so the bell can be tested. */
    NotificationCountResponse sendTest();

    // ---------------------------------------------------------- for other modules (no sign-in needed)

    /** One receiver. clientId may be null for a general message. */
    void notifyUser(Long userId, Long clientId, NotificationRequest request);

    /** All active CLIENT_ADMIN and CLIENT_VIEWER users of the client. */
    void notifyClient(Long clientId, NotificationRequest request);

    /** Owner(s), the client's manager and all active staff assigned to the client. */
    void notifyAgencyTeam(Long clientId, NotificationRequest request);
}
