package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.CampaignStatus;
import com.DM.CRM.enums.Platform;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/**
 * One campaign with its totals so far (spend, impressions, clicks, leads) and click rate / cost per lead.
 * externalCampaignId is the id on Meta once it is published. It is not a secret.
 */
public record CampaignResponse(
        Long id,
        Long clientId,
        String clientName,
        String name,
        Platform platform,
        String platformLabel,
        String objective,
        CampaignStatus status,
        String statusLabel,
        BigDecimal budget,
        LocalDate startDate,
        LocalDate endDate,
        Long ownerUserId,
        String ownerName,
        Long adAccountId,
        String adAccountName,
        String externalCampaignId,
        String notes,
        int creativeCount,
        BigDecimal spend,
        long impressions,
        long clicks,
        long leads,
        BigDecimal ctr,
        BigDecimal costPerLead,
        String decidedByName,
        Instant decidedAt,
        Instant publishedAt,
        Instant createdAt,
        Instant updatedAt) {
}
