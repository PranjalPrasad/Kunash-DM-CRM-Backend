package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.EntityStatus;
import com.DM.CRM.enums.ProductType;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * effectivePrice = what the customer pays today: offerPrice if an offer runs, else regularPrice.
 */
public record ProductResponse(
        Long id,
        Long clientId,
        Long categoryId,
        String categoryName,
        String name,
        ProductType type,
        String typeLabel,
        String unit,
        String description,
        BigDecimal regularPrice,
        BigDecimal offerPrice,
        BigDecimal effectivePrice,
        EntityStatus status,
        String statusLabel,
        Instant createdAt,
        Instant updatedAt) {
}
