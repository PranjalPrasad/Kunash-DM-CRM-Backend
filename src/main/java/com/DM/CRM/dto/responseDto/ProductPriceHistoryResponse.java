package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * One line of the price history. The first line of a product has no old prices (product added).
 */
public record ProductPriceHistoryResponse(
        Long id,
        Long productId,
        BigDecimal oldRegularPrice,
        BigDecimal oldOfferPrice,
        BigDecimal newRegularPrice,
        BigDecimal newOfferPrice,
        String reason,
        Long changedByUserId,
        String changedBy,
        Instant changedAt) {
}
