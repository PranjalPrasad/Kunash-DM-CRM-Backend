package com.DM.CRM.event;

import java.time.Instant;
import java.util.Map;

/**
 * A lead arrived from a Meta lead form (webhook or test button). The lead module (Step 13) listens,
 * saves the lead, assigns ownerUserId and notifies the owner. externalLeadId lets it skip a lead
 * that Meta delivers twice. fields = the answers (full_name, phone_number, email, city ...).
 */
public record MetaLeadReceivedEvent(
        Long clientId,
        Long formLinkId,
        Long campaignId,
        Long ownerUserId,
        String externalLeadId,
        String formName,
        Instant createdAt,
        Map<String, String> fields,
        boolean test) {
}
