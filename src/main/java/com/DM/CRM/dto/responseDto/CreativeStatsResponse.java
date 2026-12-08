package com.DM.CRM.dto.responseDto;

/**
 * Numbers for the cards on top of the Creatives screen.
 */
public record CreativeStatsResponse(
        long total,
        long draft,
        long waitingForApproval,
        long changesRequested,
        long outdated,
        long approved) {
}