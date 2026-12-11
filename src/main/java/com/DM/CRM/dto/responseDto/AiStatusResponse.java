package com.DM.CRM.dto.responseDto;

/** Answer of GET /ai/status: is real AI on, and how many questions the user has left today. */
public record AiStatusResponse(String mode, boolean live, int dailyLimit, int usedToday) {
}