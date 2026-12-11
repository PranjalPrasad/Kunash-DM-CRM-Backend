package com.DM.CRM.ai;

import com.DM.CRM.dto.responseDto.MetricsSummaryResponse;

import java.time.LocalDate;
import java.util.List;

/** Everything the AI may use to answer: the period, the totals and the biggest campaigns (largest spend first). */
public record AiContext(
        String scopeLabel,
        LocalDate from,
        LocalDate to,
        MetricsSummaryResponse totals,
        List<AiCampaignLine> campaigns) {
}
