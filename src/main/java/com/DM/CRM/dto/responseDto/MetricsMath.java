package com.DM.CRM.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Ad numbers. Every result has 2 decimals, rounded HALF_UP. A zero divisor gives 0.00 (never an error).
 * ctr = clicks / impressions x 100. cpc = spend / clicks. costPerLead = spend / leads.
 * conversionRate = conversions / clicks x 100.
 */
public final class MetricsMath {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private MetricsMath() {
    }

    public static BigDecimal ctr(long clicks, long impressions) {
        return ratio(BigDecimal.valueOf(clicks).multiply(HUNDRED), impressions);
    }

    public static BigDecimal cpc(BigDecimal spend, long clicks) {
        return ratio(MoneyUtil.nz(spend), clicks);
    }

    public static BigDecimal costPerLead(BigDecimal spend, long leads) {
        return ratio(MoneyUtil.nz(spend), leads);
    }

    public static BigDecimal conversionRate(long conversions, long clicks) {
        return ratio(BigDecimal.valueOf(conversions).multiply(HUNDRED), clicks);
    }

    private static BigDecimal ratio(BigDecimal top, long bottom) {
        if (bottom <= 0) {
            return MoneyUtil.ZERO;
        }
        return top.divide(BigDecimal.valueOf(bottom), 2, RoundingMode.HALF_UP);
    }
}
