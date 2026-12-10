package com.DM.CRM.event;

import com.DM.CRM.enums.LeadSource;

/**
 * Published after a new lead is saved (Meta form, CSV import summary excluded, or manual).
 * LeadReceivedListener tells the owner. test = a test lead from the "send test lead" button.
 */
public record LeadReceivedEvent(
        Long leadId,
        Long clientId,
        Long ownerUserId,
        String leadName,
        LeadSource source,
        String formName,
        boolean test) {
}
