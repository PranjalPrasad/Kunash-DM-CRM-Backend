package com.DM.CRM.event;

/**
 * Published by PriceChangedListener once for EACH creative it marks Outdated (same transaction).
 * Step 10 (PriceChangedTaskListener) listens to this event and creates one task per creative.
 * campaignId is null when the creative is not linked to a campaign.
 */
public record CreativeOutdatedEvent(
        Long creativeId,
        Long clientId,
        Long productId,
        String creativeTitle,
        String productName,
        Long campaignId,
        String reason) {
}