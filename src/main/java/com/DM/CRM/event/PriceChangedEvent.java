package com.DM.CRM.event;

import java.math.BigDecimal;

/**
 * Published by ProductService.changePrice() inside the same transaction.
 * The product module never calls creatives or tasks directly:
 * Step 9 (PriceChangedListener, marks creatives Outdated) and Step 10 (PriceChangedTaskListener)
 * listen to this event.
 * oldPrice / newPrice = the price the customer sees (offer price if an offer runs, else regular price).
 */
public record PriceChangedEvent(
        Long productId,
        Long clientId,
        String productName,
        BigDecimal oldPrice,
        BigDecimal newPrice,
        String reason) {
}
