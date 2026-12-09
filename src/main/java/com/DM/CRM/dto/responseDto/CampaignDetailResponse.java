package com.DM.CRM.dto.responseDto;

import java.util.List;

/** Answer of GET /campaigns/{id}. */
public record CampaignDetailResponse(
        CampaignResponse campaign,
        List<CampaignCreativeResponse> creatives,
        MetricsSummaryResponse summary) {
}
