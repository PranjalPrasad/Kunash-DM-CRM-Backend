package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.CreativeStatus;

/** A creative used by a campaign. */
public record CampaignCreativeResponse(
        Long creativeId,
        String title,
        String formatLabel,
        int currentVersion,
        CreativeStatus status,
        String statusLabel) {
}
