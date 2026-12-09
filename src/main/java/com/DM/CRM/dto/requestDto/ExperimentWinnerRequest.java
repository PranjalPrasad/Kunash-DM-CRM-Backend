package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.Size;

/**
 * Body of POST /experiments/{id}/winner. Leave variantId empty to accept the suggested winner.
 * note is added to the learning that is saved automatically.
 */
public record ExperimentWinnerRequest(
        Long variantId,
        @Size(max = 500) String note) {
}
