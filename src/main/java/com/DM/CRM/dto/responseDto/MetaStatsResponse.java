package com.DM.CRM.dto.responseDto;

public record MetaStatsResponse(
        long connections,
        long expiringOrExpired,
        long activeFormLinks,
        long totalLeads,
        long errorsLast24Hours) {
}
