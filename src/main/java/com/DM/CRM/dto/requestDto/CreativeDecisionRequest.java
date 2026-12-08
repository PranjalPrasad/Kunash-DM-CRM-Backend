package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.Size;

/**
 * Body of POST /creatives/{id}/approve and /request-changes. The body is optional for approve.
 * comment is required for request-changes.
 * decidedByName is needed ONLY when agency staff (Owner or Manager) record a decision the client gave
 * outside the CRM (call, WhatsApp). A client admin decides as himself, the name comes from the login.
 */
public record CreativeDecisionRequest(
        @Size(max = 500) String comment,
        @Size(max = 150) String decidedByName) {
}