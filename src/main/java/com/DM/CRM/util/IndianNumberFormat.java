package com.DM.CRM.util;

import java.math.BigDecimal;

/** Money with Indian digit grouping and 2 decimals: 3422000.5 gives 34,22,000.50. */
public final class IndianNumberFormat {

    private IndianNumberFormat() {
    }

    public static String money(BigDecimal amount) {
        BigDecimal value = MoneyUtil.round(amount);
        String text = value.abs().toPlainString();
        int dot = text.indexOf('.');
        String whole = dot < 0 ? text : text.substring(0, dot);
        String fraction = dot < 0 ? "00" : text.substring(dot + 1);
        StringBuilder grouped = new StringBuilder();
        int length = whole.length();
        if (length <= 3) {
            grouped.append(whole);
        } else {
            String lastThree = whole.substring(length - 3);
            String rest = whole.substring(0, length - 3);
            int first = rest.length() % 2;
            if (first > 0) {
                grouped.append(rest, 0, first).append(',');
            }
            for (int i = first; i < rest.length(); i += 2) {
                grouped.append(rest, i, i + 2).append(',');
            }
            grouped.append(lastThree);
        }
        return (value.signum() < 0 ? "-" : "") + grouped + "." + fraction;
    }
}