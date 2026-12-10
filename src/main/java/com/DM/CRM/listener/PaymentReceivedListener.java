package com.DM.CRM.listener;

import com.DM.CRM.dto.requestDto.NotificationRequest;
import com.DM.CRM.enums.NotificationType;
import com.DM.CRM.event.PaymentReceivedEvent;
import com.DM.CRM.service.NotificationService;
import com.DM.CRM.util.IndianNumberFormat;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Billing chain, last link: tells the agency team and the client's users that money was received
 * (in-app, plus email or WhatsApp as set in the notification settings).
 */
@Component
public class PaymentReceivedListener {

    private final NotificationService notificationService;

    public PaymentReceivedListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onPaymentReceived(PaymentReceivedEvent event) {
        String amount = "\u20B9" + IndianNumberFormat.money(event.amount());
        String state = event.fullyPaid() ? "The invoice is fully paid."
                : "Balance \u20B9" + IndianNumberFormat.money(event.balanceAfter()) + ".";
        String link = "invoices.html?id=" + event.invoiceId();
        notificationService.notifyAgencyTeam(event.clientId(), new NotificationRequest(NotificationType.PAYMENT,
                "Payment received: " + amount, event.invoiceNumber() + " (" + event.mode().getLabel() + "). " + state,
                event.invoiceId(), link));
        notificationService.notifyClient(event.clientId(), new NotificationRequest(NotificationType.PAYMENT,
                "Payment received, thank you", amount + " received for " + event.invoiceNumber() + ". " + state,
                event.invoiceId(), link));
    }
}