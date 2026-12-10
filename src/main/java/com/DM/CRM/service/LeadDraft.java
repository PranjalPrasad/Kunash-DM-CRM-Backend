package com.DM.CRM.service;

import com.DM.CRM.enums.LeadSource;

import java.time.Instant;

/**
 * Everything LeadFactory needs to save a new lead, whatever the source (Meta form, CSV file, typed in).
 * Not an API body, so it has no validation annotations: the callers check the values first.
 */
public record LeadDraft(
        Long clientId,
        Long campaignId,
        Long formLinkId,
        String externalLeadId,
        String name,
        String phone,
        String email,
        String city,
        LeadSource source,
        Long ownerUserId,
        Instant receivedAt,
        String notes,
        boolean test) {
}
