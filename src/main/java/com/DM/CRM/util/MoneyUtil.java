package com.DM.CRM.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Money helpers. Money is always BigDecimal with 2 decimals, rounded HALF_UP.
 */
public final class MoneyUtil {

    public static final BigDecimal ZERO = BigDecimal.ZERO.setScale(2);
    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private MoneyUtil() {
    }

    /** Null becomes 0.00. */
    public static BigDecimal nz(BigDecimal value) {
        return value == null ? ZERO : value;
    }

    public static BigDecimal round(BigDecimal value) {
        return nz(value).setScale(2, RoundingMode.HALF_UP);
    }

    /** amount x percent / 100, rounded. Example: percentOf(29000, 18) = 5220.00 */
    public static BigDecimal percentOf(BigDecimal amount, BigDecimal percent) {
        return round(nz(amount).multiply(nz(percent)).divide(HUNDRED, 6, RoundingMode.HALF_UP));
    }

    public static BigDecimal add(BigDecimal a, BigDecimal b) {
        return round(nz(a).add(nz(b)));
    }

    public static BigDecimal subtract(BigDecimal a, BigDecimal b) {
        return round(nz(a).subtract(nz(b)));
    }

    public static BigDecimal multiply(BigDecimal a, BigDecimal b) {
        return round(nz(a).multiply(nz(b)));
    }

    public static boolean isPositive(BigDecimal value) {
        return value != null && value.signum() > 0;
    }
}
