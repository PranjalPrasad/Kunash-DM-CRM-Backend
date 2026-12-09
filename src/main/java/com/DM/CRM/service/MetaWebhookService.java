package com.DM.CRM.service;

import com.DM.CRM.entity.MetaFormLink;
import com.DM.CRM.provider.dto.MetaLeadData;

/** Public webhook side of Meta. No signed-in user here: the signature is the proof. */
public interface MetaWebhookService {

    /** GET step. Returns the challenge when mode and token are right, otherwise throws ForbiddenException. */
    String verify(String mode, String verifyToken, String challenge);

    /** POST step. Checks the signature first, then handles every leadgen change. Never fails for one bad lead. */
    void receive(String rawBody, String signatureHeader);

    /** Counts the lead on the form link, writes the log line and publishes MetaLeadReceivedEvent. */
    void ingest(MetaFormLink link, MetaLeadData lead, boolean test);
}
