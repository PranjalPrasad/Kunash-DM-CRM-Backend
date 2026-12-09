package com.DM.CRM.provider.dto;

import java.math.BigDecimal;

public record PaymentLinkResult(String externalId, String url, BigDecimal amount) {
}
