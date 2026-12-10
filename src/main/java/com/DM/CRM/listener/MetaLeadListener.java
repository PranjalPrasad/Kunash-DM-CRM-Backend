package com.DM.CRM.listener;

import com.DM.CRM.event.MetaLeadReceivedEvent;
import com.DM.CRM.service.LeadService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Lead chain, first link: a lead arrived from a Meta lead form (webhook or test button).
 * The lead service saves it in its own transaction, so one failed lead never breaks the webhook call.
 */
@Component
public class MetaLeadListener {

    private final LeadService leadService;

    public MetaLeadListener(LeadService leadService) {
        this.leadService = leadService;
    }

    @EventListener
    public void onMetaLeadReceived(MetaLeadReceivedEvent event) {
        leadService.receiveFromMeta(event);
    }
}
