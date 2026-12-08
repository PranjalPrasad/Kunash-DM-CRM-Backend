package com.DM.CRM.dto.responseDto;

import java.time.LocalDate;

/**
 * The four small stat boxes on the Communication tab of Client 360.
 */
public record CommunicationSummaryResponse(
        long interactions,
        LocalDate lastContactDate,
        String lastContactType,
        long openCommitments,
        long overdueCommitments,
        long requirementChanges) {
}
