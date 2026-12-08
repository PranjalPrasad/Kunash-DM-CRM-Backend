package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.EntityStatus;

import java.time.Instant;
import java.time.LocalDate;

/**
 * Client as the browser sees it. managerName is looked up from the users table.
 */
public record ClientResponse(
        Long id,
        String name,
        String industry,
        String contactName,
        String phone,
        String email,
        String website,
        String gstin,
        String address,
        String city,
        String state,
        String serviceScope,
        String paymentMethod,
        Long managerUserId,
        String managerName,
        EntityStatus status,
        String statusLabel,
        LocalDate clientSince,
        Instant createdAt) {
}
