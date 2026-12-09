package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body of POST /clients/{id}/learnings. campaignId is optional. */
public record LearningRequest(
        Long campaignId,
        @NotBlank @Size(max = 1000) String text) {
}
