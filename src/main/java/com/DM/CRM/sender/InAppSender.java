package com.DM.CRM.sender;

import com.DM.CRM.entity.Notification;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.repository.NotificationRepository;
import org.springframework.stereotype.Component;

/**
 * In-app channel: saves the message in the notifications table (the bell icon reads it).
 * Always on for every event.
 */
@Component
public class InAppSender implements NotificationChannelSender {

    private final NotificationRepository notificationRepository;

    public InAppSender(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public String channelKey() {
        return IN_APP;
    }

    @Override
    public boolean supports(NotificationType type) {
        return true;
    }

    @Override
    public void send(NotificationMessage message) {
        Notification n = new Notification();
        n.setUserId(message.userId());
        n.setClientId(message.clientId());
        n.setType(message.type());
        n.setTitle(message.title());
        n.setMessage(message.message());
        n.setTargetId(message.targetId());
        n.setLinkUrl(message.linkUrl());
        n.setRead(false);
        notificationRepository.save(n);
    }
}
