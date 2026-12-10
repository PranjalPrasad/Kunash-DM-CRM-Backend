package com.DM.CRM.listener;

import com.DM.CRM.dto.requestDto.NotificationRequest;
import com.DM.CRM.enums.LeadSource;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.event.LeadReceivedEvent;
import com.DM.CRM.service.NotificationService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Lead chain, last link: tells the lead owner about a new lead (in-app, plus email or WhatsApp
 * as set in the notification settings).
 */
@Component
public class LeadReceivedListener {

    private final NotificationService notificationService;

    public LeadReceivedListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onLeadReceived(LeadReceivedEvent event) {
        if (event.ownerUserId() == null) {
            return;
        }
        String title = (event.test() ? "Test lead: " : "New lead: ") + event.leadName();
        String message = event.source() == LeadSource.META_FORM && event.formName() != null
                ? "From the Meta form " + event.formName() : event.source().getLabel();
        notificationService.notifyUser(event.ownerUserId(), event.clientId(), new NotificationRequest(NotificationType.LEAD,
                title, message, event.leadId(), "leads.html?id=" + event.leadId()));
    }
}
