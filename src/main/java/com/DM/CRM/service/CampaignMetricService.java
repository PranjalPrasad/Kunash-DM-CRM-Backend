package com.DM.CRM.service;

import com.DM.CRM.dto.requestDto.CampaignMetricRequest;
import com.DM.CRM.dto.responseDto.CampaignMetricResponse;
import com.DM.CRM.dto.responseDto.CampaignMetricsResponse;

import java.time.LocalDate;

/**
 * Step 12: daily numbers of a campaign. Typed in by hand now; the daily sync job (Step 18) will write the same rows.
 */
public interface CampaignMetricService {

    /** from and to are optional. With both empty, every day is returned. */
    CampaignMetricsResponse get(Long campaignId, LocalDate from, LocalDate to);

    /** Adds the day, or replaces it when the date already has a row. */
    CampaignMetricResponse save(Long campaignId, CampaignMetricRequest request);
}
