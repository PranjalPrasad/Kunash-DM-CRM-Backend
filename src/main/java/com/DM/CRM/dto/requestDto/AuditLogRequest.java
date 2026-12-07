package com.DM.CRM.dto.requestDto;


import com.DM.CRM.enums.AuditCategory;

import java.time.LocalDate;

/**
 * Filters of GET /api/audit-logs. Every field is optional. from and to are dates (to is included).
 */
public record AuditLogRequest(
        AuditCategory category,
        Long userId,
        Long clientId,
        LocalDate from,
        LocalDate to,
        int page,
        int size) {
}
