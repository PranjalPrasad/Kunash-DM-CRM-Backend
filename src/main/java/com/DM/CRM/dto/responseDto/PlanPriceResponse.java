package com.DM.CRM.dto.responseDto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One price of a plan with the date it starts. Amounts are in INR, before GST. */
public record PlanPriceResponse(BigDecimal monthlyPrice, BigDecimal setupFee, BigDecimal gstPercent, LocalDate effectiveFrom) {
}
