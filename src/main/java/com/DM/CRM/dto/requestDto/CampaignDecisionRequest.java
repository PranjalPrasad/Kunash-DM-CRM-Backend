package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.Size;

/**
 * Body of approve and request-changes on a campaign.
 * A client user sends only the comment. Agency staff who record a decision the client gave outside the CRM
 * must also send decidedByName. A comment is required when asking for changes.
 */
public record CampaignDecisionRequest(
        @Size(max = 150) String decidedByName,
        @Size(max = 500) String comment) {
}
