package com.DM.CRM.dto.responseDto;

import java.time.Instant;

/**
 * One line of the timeline in the detail panel. kind is VERSION, COMMENT or an ApprovalAction name
 * (SUBMITTED, APPROVED, CHANGES_REQUESTED, MARKED_OUTDATED). Newest line first.
 */
public record CreativeHistoryResponse(
        String kind,
        String text,
        Long byId,
        String byName,
        String byRole,
        Integer versionNo,
        Instant at) {
}