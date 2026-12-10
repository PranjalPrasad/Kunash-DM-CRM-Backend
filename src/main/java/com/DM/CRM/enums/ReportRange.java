package com.DM.CRM.enums;

import java.time.LocalDate;

/**
 * The period a saved report covers, counted from the day it runs.
 * The last-7 and last-30 periods end yesterday, because today's numbers are not complete yet.
 */
public enum ReportRange {

    LAST_7_DAYS("Last 7 days"),
    LAST_30_DAYS("Last 30 days"),
    LAST_MONTH("Last month"),
    MONTH_TO_DATE("Month to date");

    private final String label;

    ReportRange(String label) {
        this.label = label;
    }

    /** Text exactly as the frontend screens show it. */
    public String getLabel() {
        return label;
    }

    public LocalDate from(LocalDate today) {
        return switch (this) {
            case LAST_7_DAYS -> today.minusDays(7);
            case LAST_30_DAYS -> today.minusDays(30);
            case LAST_MONTH -> today.withDayOfMonth(1).minusMonths(1);
            case MONTH_TO_DATE -> today.withDayOfMonth(1);
        };
    }

    public LocalDate to(LocalDate today) {
        return switch (this) {
            case LAST_7_DAYS, LAST_30_DAYS -> today.minusDays(1);
            case LAST_MONTH -> today.withDayOfMonth(1).minusDays(1);
            case MONTH_TO_DATE -> today;
        };
    }

    public static ReportRange fromLabel(String label) {
        for (ReportRange value : values()) {
            if (value.label.equalsIgnoreCase(label) || value.name().equalsIgnoreCase(label)) {
                return value;
            }
        }
        throw new IllegalArgumentException("Unknown ReportRange: " + label);
    }
}
