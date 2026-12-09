package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;

/** Cards on top of the Campaigns screen. activeBudget = budget of Active campaigns. totalSpend = all recorded spend. */
public record CampaignStatsResponse(
        long total,
        long draft,
        long waitingForApproval,
        long approved,
        long scheduled,
        long active,
        long paused,
        long completed,
        BigDecimal activeBudget,
        BigDecimal totalSpend) {
}
