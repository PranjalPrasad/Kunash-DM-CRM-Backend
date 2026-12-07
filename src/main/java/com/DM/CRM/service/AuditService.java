package com.DM.CRM.service;


import com.DM.CRM.enums.AuditCategory;

/**
 * The only thing other modules need. Call it as the LAST step of a service method, inside the same transaction:
 * auditService.record(AuditCategory.PRICE_CHANGE, clientId, productId, "Offer price 3999 to 4499").
 * The signed-in user is read automatically. When nobody is signed in (scheduler, webhook) the actor is "System".
 */
public interface AuditService {

    void record(AuditCategory category, Long clientId, Long targetId, String text);
}
