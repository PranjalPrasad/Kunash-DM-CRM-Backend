package com.DM.CRM.ai;

import java.math.BigDecimal;

/** One campaign in the AI context: its details and its numbers for the period. All maths is done on the server. */
public record AiCampaignLine(
        String name,
        String clientName,
        String platform,
        String status,
        BigDecimal budget,
        BigDecimal spend,
        long impressions,
        long clicks,
        long leads,
        long conversions,
        BigDecimal ctr,
        BigDecimal cpc,
        BigDecimal costPerLead,
        BigDecimal conversionRate) {
}
