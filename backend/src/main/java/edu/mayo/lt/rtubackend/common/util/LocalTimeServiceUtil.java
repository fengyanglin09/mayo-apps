package edu.mayo.lt.rtubackend.common.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;


/***
 *
 * Instant now = Instant.now();
 *
 * formatInstantStandard(now);
 * // → 2025-12-23 10:42:18 CST
 *
 * formatInstantMilitary(now);
 * // → 2025-12-23 22:42:18
 *
 * */


public class LocalTimeServiceUtil {

    // Standard display (12/24-hour depends on pattern; includes zone)
    private static final DateTimeFormatter STANDARD_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

    // Military time (24-hour, no AM/PM)
    private static final DateTimeFormatter MILITARY_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Convert a LocalDateTime (interpreted as SYSTEM DEFAULT time zone)
     * into an Instant for database persistence.
     */
    public static Instant toInstantFromSystemLocal(LocalDateTime localDateTime) {
        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        ZoneId zone = ZoneId.systemDefault();
        return localDateTime.atZone(zone).toInstant();
    }

    /**
     * Convert an Instant (UTC moment) into LocalDateTime in SYSTEM DEFAULT time zone.
     */
    public static LocalDateTime toSystemLocalDateTime(Instant instant) {
        Objects.requireNonNull(instant, "instant must not be null");

        ZoneId zone = ZoneId.systemDefault();
        return LocalDateTime.ofInstant(instant, zone);
    }

    /**
     * Format an Instant as a local-time string (STANDARD format).
     * Example: 2025-12-23 10:42:18 CST
     */
    public static String formatInstantStandard(Instant instant) {
        Objects.requireNonNull(instant, "instant must not be null");

        ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
        return STANDARD_FORMATTER.format(zdt);
    }

    /**
     * Format an Instant as a local-time string (MILITARY / 24-hour format).
     * Example: 2025-12-23 22:42:18
     */
    public static String formatInstantMilitary(Instant instant) {
        Objects.requireNonNull(instant, "instant must not be null");

        ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
        return MILITARY_FORMATTER.format(zdt);
    }

    /**
     * Format a LocalDateTime as a local-time string (STANDARD format).
     */
    public static String formatLocalDateTimeStandard(LocalDateTime localDateTime) {
        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        ZonedDateTime zdt = localDateTime.atZone(ZoneId.systemDefault());
        return STANDARD_FORMATTER.format(zdt);
    }

    /**
     * Format a LocalDateTime as a local-time string (MILITARY / 24-hour format).
     */
    public static String formatLocalDateTimeMilitary(LocalDateTime localDateTime) {
        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        ZonedDateTime zdt = localDateTime.atZone(ZoneId.systemDefault());
        return MILITARY_FORMATTER.format(zdt);
    }
}
