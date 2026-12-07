package com.DM.CRM.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;

/**
 * Date helpers. The frontend hard-coded today's date; the backend always uses the real date
 * in the agency time zone (Asia/Kolkata).
 */
public final class DateTimeUtil {

    public static final ZoneId AGENCY_ZONE = ZoneId.of("Asia/Kolkata");

    private DateTimeUtil() {
    }

    public static LocalDate today() {
        return LocalDate.now(AGENCY_ZONE);
    }

    public static Instant now() {
        return Instant.now();
    }

    public static LocalDate toLocalDate(Instant instant) {
        return instant == null ? null : instant.atZone(AGENCY_ZONE).toLocalDate();
    }

    public static Instant startOfDay(LocalDate date) {
        return date.atStartOfDay(AGENCY_ZONE).toInstant();
    }

    /** Days from 'from' to 'to'. Negative when 'to' is before 'from'. */
    public static long daysBetween(LocalDate from, LocalDate to) {
        return ChronoUnit.DAYS.between(from, to);
    }

    public static boolean isPast(LocalDate date) {
        return date != null && date.isBefore(today());
    }
}
