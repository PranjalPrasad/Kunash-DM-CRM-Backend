package com.DM.CRM.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Body of POST /ai/campaigns/ask.
 * clientId and campaignId are optional (without them the question is about every client the caller may open).
 * from and to are optional (default: last 30 days). The numbers are read on the server, the browser never sends them.
 */
public record AiAskRequest(
        Long clientId,
        Long campaignId,
        @NotBlank @Size(max = 500) String question,
        LocalDate from,
        LocalDate to) {
}