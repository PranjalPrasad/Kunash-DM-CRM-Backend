package com.DM.CRM.dto.responseDto;

import java.time.LocalDate;
import java.util.List;

/** Answer of GET /campaigns/{id}/metrics. from and to are empty when no period was asked for. */
public record CampaignMetricsResponse(
        Long campaignId,
        LocalDate from,
        LocalDate to,
        MetricsSummaryResponse summary,
        List<CampaignMetricResponse> daily) {
}
