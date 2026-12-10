package com.DM.CRM.dto.responseDto;

import com.DM.CRM.enums.PaymentLinkStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record PaymentLinkResponse(
        Long id,
        Long invoiceId,
        String url,
        BigDecimal amount,
        PaymentLinkStatus status,
        String statusLabel,
        Instant paidAt,
        Instant createdAt) {
}