package com.DM.CRM.util;

import java.math.BigDecimal;

/**
 * Amount in words with the Indian system (thousand, lakh, crore), as printed on GST invoices.
 * Example: 34220.00 gives "Rupees Thirty Four Thousand Two Hundred Twenty Only".
 */
public final class AmountInWords {

    private static final String[] BELOW_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    private AmountInWords() {
    }

    public static String rupees(BigDecimal amount) {
        BigDecimal value = MoneyUtil.round(amount).abs();
        long rupees = value.longValue();
        int paise = value.subtract(BigDecimal.valueOf(rupees)).movePointRight(2).intValue();
        StringBuilder text = new StringBuilder("Rupees ");
        text.append(rupees == 0 ? "Zero" : words(rupees));
        if (paise > 0) {
            text.append(" and ").append(below100(paise)).append(" Paise");
        }
        return text.append(" Only").toString();
    }

    private static String words(long number) {
        long n = number;
        StringBuilder text = new StringBuilder();
        if (n >= 10_000_000L) {
            text.append(words(n / 10_000_000L)).append(" Crore ");
            n %= 10_000_000L;
        }
        if (n >= 100_000L) {
            text.append(below100(n / 100_000L)).append(" Lakh ");
            n %= 100_000L;
        }
        if (n >= 1_000L) {
            text.append(below100(n / 1_000L)).append(" Thousand ");
            n %= 1_000L;
        }
        if (n >= 100L) {
            text.append(BELOW_20[(int) (n / 100L)]).append(" Hundred ");
            n %= 100L;
        }
        if (n > 0) {
            text.append(below100(n));
        }
        return text.toString().trim();
    }

    private static String below100(long n) {
        if (n < 20) {
            return BELOW_20[(int) n];
        }
        String ones = BELOW_20[(int) (n % 10)];
        return ones.isEmpty() ? TENS[(int) (n / 10)] : TENS[(int) (n / 10)] + " " + ones;
    }
}