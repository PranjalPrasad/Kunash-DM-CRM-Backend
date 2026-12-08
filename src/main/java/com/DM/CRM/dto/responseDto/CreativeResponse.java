package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.CreativeFormat;
import com.DM.CRM.enums.CreativeStatus;

import java.time.Instant;
import java.util.List;

/**
 * waitingDays is filled only while the status is WAITING_FOR_APPROVAL (0 = submitted today).
 * media = the files of the current version. campaignName is filled once campaigns exist (Step 12).
 */
public record CreativeResponse(
        Long id,
        Long clientId,
        String clientName,
        Long productId,
        String productName,
        Long campaignId,
        String campaignName,
        String title,
        CreativeFormat format,
        String formatLabel,
        int currentVersion,
        CreativeStatus status,
        String statusLabel,
        String offer,
        String caption,
        String link,
        String outdatedReason,
        Integer waitingDays,
        String decidedByName,
        Instant decidedAt,
        List<CreativeMediaResponse> media,
        Instant createdAt,
        Instant updatedAt) {
}