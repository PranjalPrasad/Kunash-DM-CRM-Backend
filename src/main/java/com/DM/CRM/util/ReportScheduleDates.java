package com.DM.CRM.util;

import com.DM.CRM.enums.ReportFrequency;

import java.time.LocalDate;

/**
 * Works out the next run date of a saved report. Always a date AFTER the given one, so a job that runs
 * twice on the same day never sends the same report twice. Monthly reports use day 1 to 28 so every month has the day.
 */
public final class ReportScheduleDates {

    private ReportScheduleDates() {
    }

    public static LocalDate next(ReportFrequency frequency, Integer dayOfWeek, Integer dayOfMonth, LocalDate after) {
        LocalDate date = after.plusDays(1);
        if (frequency == ReportFrequency.DAILY) {
            return date;
        }
        if (frequency == ReportFrequency.WEEKLY) {
            while (date.getDayOfWeek().getValue() != dayOfWeek) {
                date = date.plusDays(1);
            }
            return date;
        }
        while (date.getDayOfMonth() != dayOfMonth) {
            date = date.plusDays(1);
        }
        return date;
    }
}
