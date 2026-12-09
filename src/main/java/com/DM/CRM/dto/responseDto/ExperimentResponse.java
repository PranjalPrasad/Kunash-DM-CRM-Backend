package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.ExperimentStatus;

import java.time.LocalDate;
import java.util.List;

/**
 * An experiment with its variants. suggestedVariantId is what the system would pick (empty when there is too
 * little data or a tie). winnerVariantId is the variant a person confirmed.
 */
public record ExperimentResponse(
        Long id,
        Long clientId,
        Long campaignId,
        String campaignName,
        String name,
        String hypothesis,
        String variable,
        ExperimentStatus status,
        String statusLabel,
        Long winnerVariantId,
        Long suggestedVariantId,
        LocalDate startedOn,
        LocalDate endedOn,
        List<ExperimentVariantResponse> variants) {
}
