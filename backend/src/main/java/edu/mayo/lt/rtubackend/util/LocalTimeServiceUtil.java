package edu.mayo.lt.rtubackend.util;

import lombok.extern.slf4j.Slf4j;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Objects;

@Slf4j
public class LocalTimeServiceUtil {

    // Standard display (12/24-hour depends on pattern; includes zone)
    private static final DateTimeFormatter STANDARD_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z");

    // Military time (24-hour, no AM/PM)
    private static final DateTimeFormatter MILITARY_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static Instant toInstantFromSystemLocal(LocalDateTime localDateTime) {
//        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        if(Objects.isNull(localDateTime)) {
            log.info("instant is null");
            return null;
        }

        ZoneId zone = ZoneId.systemDefault();
        return localDateTime.atZone(zone).toInstant();
    }

    /**
     * Convert an Instant (UTC moment) into LocalDateTime in SYSTEM DEFAULT time zone.
     */
    public static LocalDateTime toSystemLocalDateTime(Instant instant) {

        if(Objects.isNull(instant)) {
            log.info("instant is null");
            return null;
        }


        ZoneId zone = ZoneId.systemDefault();
        return LocalDateTime.ofInstant(instant, zone);
    }


    public static String formatInstantStandard(Instant instant) {
        if(Objects.isNull(instant)) {
            log.info("instant is null");
            return null;
        }

        ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
        return STANDARD_FORMATTER.format(zdt);
    }


    public static String formatInstantMilitary(Instant instant) {
        Objects.requireNonNull(instant, "instant must not be null");

        ZonedDateTime zdt = instant.atZone(ZoneId.systemDefault());
        return MILITARY_FORMATTER.format(zdt);
    }


    public static String formatLocalDateTimeStandard(LocalDateTime localDateTime) {
        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        ZonedDateTime zdt = localDateTime.atZone(ZoneId.systemDefault());
        return STANDARD_FORMATTER.format(zdt);
    }


    public static String formatLocalDateTimeMilitary(LocalDateTime localDateTime) {
        Objects.requireNonNull(localDateTime, "localDateTime must not be null");

        ZonedDateTime zdt = localDateTime.atZone(ZoneId.systemDefault());
        return MILITARY_FORMATTER.format(zdt);
    }

    /**
     * Parse a date/time string into an Instant.
     *
     * This method tries several common formats in order:
     *  - ISO_INSTANT (e.g. 2026-03-04T22:32:00.000Z)
     *  - ISO_OFFSET_DATE_TIME (e.g. 2026-03-04T22:32:00-06:00)
     *  - RFC_1123_DATE_TIME (e.g. Wed, 04 Mar 2026 22:32:00 GMT)
     *  - A JS Date.toString() style pattern like: "Wed Mar 04 2026 15:58:00 GMT-0600 (Central Standard Time)"
     *
     * If parsing fails for all attempted patterns a DateTimeParseException is thrown.
     */
    public static Instant parseStringToInstant(String input) {
        if (input == null) {
            throw new DateTimeParseException("input is null", "", 0);
        }

        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            throw new DateTimeParseException("input is empty", input, 0);
        }

        // Try ISO instant first (fast path)
        try {
            return Instant.parse(trimmed);
        } catch (DateTimeParseException ignored) {
            // fall through to other parsers
        }

        // Try ISO offset datetime
        try {
            OffsetDateTime odt = OffsetDateTime.parse(trimmed, DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            return odt.toInstant();
        } catch (DateTimeParseException ignored) {
        }

        // Try RFC-1123 (HTTP date) e.g. "Wed, 04 Mar 2026 22:32:00 GMT"
        try {
            ZonedDateTime zdt = ZonedDateTime.parse(trimmed, DateTimeFormatter.RFC_1123_DATE_TIME);
            return zdt.toInstant();
        } catch (DateTimeParseException ignored) {
        }

        // Try JS Date.toString() like: "Wed Mar 04 2026 15:58:00 GMT-0600 (Central Standard Time)"
        // Remove any trailing parenthesis block " (Central Standard Time)"
        String withoutParen = trimmed.replaceAll("\\s*\\(.*\\)$", "");
        DateTimeFormatter jsFormatter = DateTimeFormatter.ofPattern("EEE MMM dd yyyy HH:mm:ss 'GMT'Z", Locale.ENGLISH);
        try {
            // parse as ZonedDateTime using the formatter
            ZonedDateTime zdt = ZonedDateTime.parse(withoutParen, jsFormatter.withZone(ZoneId.systemDefault()));
            return zdt.toInstant();
        } catch (DateTimeParseException ignored) {
        }

        // As a last resort, try parsing as a local date-time (no zone) then assume system default zone
        try {
            LocalDateTime ldt = LocalDateTime.parse(trimmed, MILITARY_FORMATTER);
            return toInstantFromSystemLocal(ldt);
        } catch (DateTimeParseException ignored) {
        }

        // nothing worked
        throw new DateTimeParseException("Unrecognized date/time format", input, 0);
    }

    /**
     * Safe variant: returns null instead of throwing when input is null/empty or unparseable.
     */
    public static Instant parseInstantOrNull(String input) {
        try {
            return parseStringToInstant(input);
        } catch (Exception ex) {
            log.debug("Failed to parse instant from input='{}' : {}", input, ex.getMessage());
            return null;
        }
    }
}
