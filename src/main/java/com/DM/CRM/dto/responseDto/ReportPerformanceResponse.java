package com.DM.CRM.dto.responseDto;

import java.time.LocalDate;
import java.util.List;

/**
 * Answer of GET /reports/performance. scopeLabel is a campaign name, a client name or "All clients".
 * clientId is the asked client, or the only client the caller may open. campaignId is set only for a campaign report.
 * byDay has only the days that have numbers.
 */
public record ReportPerformanceResponse(
        LocalDate from,
        LocalDate to,
        String scopeLabel,
        Long clientId,
        Long campaignId,
        MetricsSummaryResponse totals,
        List<ReportRowResponse> byClient,
        List<ReportRowResponse> byCampaign,
        List<ReportRowResponse> byPlatform,
        List<ReportDayRowResponse> byDay,
        ReportLeadSummaryResponse leads) {
}
