package com.DM.CRM.dto.responseDto;

/**
 * Numbers for the cards on top of the Tasks screen.
 */
public record TaskStatsResponse(
        long open,
        long dueToday,
        long overdue,
        long inReview,
        long done) {
}