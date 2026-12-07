package com.DM.CRM.dto.responseDto;

/**
 * Result of "Verify integrity". valid = false means an old row was changed or removed.
 * brokenAtId is the first row whose link or hash does not match (null when valid).
 */
public record AuditVerifyResponse(boolean valid, long checked, Long brokenAtId, String message) {
}
