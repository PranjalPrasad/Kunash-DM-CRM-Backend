package com.DM.CRM.dto.responseDto;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Answer of POST /ai/campaigns/ask. mode is demo (numbers summary, AI switched off) or gemini (real AI answer).
 * from, to and campaignsUsed tell the screen which numbers the answer is based on.
 */
public record AiAnswerResponse(
        String answer,
        String mode,
        LocalDate from,
        LocalDate to,
        int campaignsUsed,
        int remainingToday,
        Instant generatedAt) {
}