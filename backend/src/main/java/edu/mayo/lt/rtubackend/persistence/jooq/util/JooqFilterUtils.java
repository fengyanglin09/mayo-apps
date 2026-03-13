package edu.mayo.lt.rtubackend.persistence.jooq.util;

import edu.mayo.lt.rtubackend.common.model.PageRequest;
import org.jooq.Condition;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.DSL;

import java.math.BigDecimal;
import java.time.*;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.jooq.impl.DSL.noCondition;

/**
 * Generic filter builder for jOOQ + SQL Server.
 *
 * Key goals:
 *  - Accepts filter values as strings (your API payload).
 *  - Works even when jOOQ generated fields are Object / SQLDataType.OTHER (common with views / unknown types).
 *  - Uses SQL Server TRY_CONVERT for NUMERIC / BOOLEAN / DATES to avoid hard conversion errors.
 *
 * Supported:
 *  - TEXT: STARTS_WITH, CONTAINS, NOT_CONTAINS, ENDS_WITH, EQUALS, NOT_EQUALS, IN, NOT_IN
 *  - BOOLEAN: EQUALS, NOT_EQUALS, IN, NOT_IN   (via TRY_CONVERT(bit,...))
 *  - NUMERIC: EQUALS, NOT_EQUALS, BEFORE, AFTER, ON_OR_BEFORE, ON_OR_AFTER, BETWEEN, IN, NOT_IN
 *             (via TRY_CONVERT(decimal(38,10),...))
 *  - DATES:   EQUALS, NOT_EQUALS, BEFORE, AFTER, ON_OR_BEFORE, ON_OR_AFTER, BETWEEN, IN, NOT_IN
 *             - If value is ISO instant ("...Z") or offset ("...+00:00"), compare as Instant via TRY_CONVERT(datetimeoffset,...)
 *             - If value is local datetime/date, compare as LocalDateTime via TRY_CONVERT(datetime2,...)
 *
 * BETWEEN:
 *  - Timestamp BETWEEN is inclusive: col between lo and hi
 *  - Date-only BETWEEN uses whole-day semantics (recommended):
 *        start >= dayStart AND < nextDayStart (end is exclusive)
 *    (This prevents "end date at 00:00" from excluding the rest of that day)
 *
 * Unknown field or unparsable values => returns null (ignored).
 */
public final class JooqFilterUtils {

    private JooqFilterUtils() {}

    public static Condition andAll(Table<?> table,
                                   List<PageRequest.Filter> filters,
                                   Set<String> allowedFields) {
        Condition c = noCondition();
        if (table == null || filters == null || filters.isEmpty()) return c;

        for (var f : filters) {
            Condition one = toCondition(table, f, allowedFields);
            if (one != null) c = c.and(one);
        }
        return c;
    }

    public static Condition toCondition(Table<?> table,
                                        PageRequest.Filter filter,
                                        Set<String> allowedFields) {
        if (table == null || filter == null) return null;
        if (filter.field() == null || filter.field().isBlank()) return null;

        String fieldName = filter.field().trim();
        if (!isAllowed(fieldName, allowedFields)) return null;

        Field<?> dbField = fieldFromTable(table, fieldName);
        if (dbField == null) return null;

        PageRequest.Filter.ValueType vt = filter.valueType();
        if (vt == null) return null; // strongly recommend requiring valueType

        PageRequest.Filter.Condition cond = filter.condition() == null
                ? PageRequest.Filter.Condition.EQUALS
                : filter.condition();

        String v = trimToNull(filter.value());
        String vTo = trimToNull(filter.valueTo());
        List<String> values = filter.values() == null ? Collections.emptyList() : filter.values();

        // Validate required values
        if (cond == PageRequest.Filter.Condition.BETWEEN) {
            if (v == null || vTo == null) return null;
        } else if (cond == PageRequest.Filter.Condition.IN || cond == PageRequest.Filter.Condition.NOT_IN) {
            if (values.isEmpty()) return null;
        } else {
            if (v == null) return null;
        }

        return switch (vt) {
            case TEXT -> buildTextCondition(dbField, cond, v, values);
            case BOOLEAN -> buildBooleanCondition(dbField, cond, v, values);
            case NUMERIC -> buildNumericCondition(dbField, cond, v, vTo, values);
            case DATES -> buildDateCondition(dbField, cond, v, vTo, values);
        };
    }

    // ======================================================================
    // TEXT (case-insensitive)
    // ======================================================================

    private static Condition buildTextCondition(Field<?> dbField,
                                                PageRequest.Filter.Condition cond,
                                                String v,
                                                List<String> values) {
        Field<String> col = DSL.lower(dbField.cast(String.class));

        if (cond == PageRequest.Filter.Condition.IN || cond == PageRequest.Filter.Condition.NOT_IN) {
            List<String> vs = normalizeStrings(values).stream()
                    .map(s -> s.toLowerCase(Locale.ROOT))
                    .toList();
            return vs.isEmpty() ? null : applyInNotIn(col, cond, vs);
        }

        String needle = v.toLowerCase(Locale.ROOT);

        return switch (cond) {
            case STARTS_WITH -> col.like(escapeLike(needle) + "%", '!');
            case ENDS_WITH -> col.like("%" + escapeLike(needle), '!');
            case CONTAINS -> col.like("%" + escapeLike(needle) + "%", '!');
            case NOT_CONTAINS -> col.notLike("%" + escapeLike(needle) + "%", '!');
            case EQUALS -> col.eq(needle);
            case NOT_EQUALS -> col.ne(needle);
            default -> null;
        };
    }

    // ======================================================================
    // BOOLEAN (via TRY_CONVERT(bit,...))
    // ======================================================================

    private static Condition buildBooleanCondition(Field<?> dbField,
                                                   PageRequest.Filter.Condition cond,
                                                   String v,
                                                   List<String> values) {
        Field<Boolean> col = DSL.field("TRY_CONVERT(bit, {0})", Boolean.class, dbField);

        if (cond == PageRequest.Filter.Condition.IN || cond == PageRequest.Filter.Condition.NOT_IN) {
            List<Boolean> bs = values.stream()
                    .map(JooqFilterUtils::trimToNull)
                    .map(JooqFilterUtils::parseBoolean)
                    .filter(x -> x != null)
                    .toList();
            return bs.isEmpty() ? null : applyInNotIn(col, cond, bs);
        }

        Boolean b = parseBoolean(v);
        if (b == null) return null;

        return applyComparable(col, cond, b);
    }

    // ======================================================================
    // NUMERIC (via TRY_CONVERT(decimal(38,10),...))
    // ======================================================================

    private static Condition buildNumericCondition(Field<?> dbField,
                                                   PageRequest.Filter.Condition cond,
                                                   String v,
                                                   String vTo,
                                                   List<String> values) {
        Field<BigDecimal> col =
                DSL.field("TRY_CONVERT(decimal(38,10), {0})", BigDecimal.class, dbField);

        if (cond == PageRequest.Filter.Condition.IN || cond == PageRequest.Filter.Condition.NOT_IN) {
            List<BigDecimal> ns = values.stream()
                    .map(JooqFilterUtils::trimToNull)
                    .map(JooqFilterUtils::parseBigDecimal)
                    .filter(x -> x != null)
                    .toList();
            return ns.isEmpty() ? null : applyInNotIn(col, cond, ns);
        }

        if (cond == PageRequest.Filter.Condition.BETWEEN) {
            BigDecimal n1 = parseBigDecimal(v);
            BigDecimal n2 = parseBigDecimal(vTo);
            if (n1 == null || n2 == null) return null;
            return applyBetweenInclusive(col, n1, n2);
        }

        BigDecimal n = parseBigDecimal(v);
        if (n == null) return null;

        return applyComparable(col, cond, n);
    }

    // ======================================================================
    // DATES
    //
    // Input formats supported:
    //  - Instant/UTC: "2020-01-06T23:14:00.000Z" (your UI) -> parse Instant
    //  - Offset:      "2020-01-06T23:14:00+00:00" -> parse OffsetDateTime -> Instant
    //  - Local:       "2020-01-06T23:14:00" or "2020-01-06 23:14:00" -> LocalDateTime
    //  - Date-only:   "2020-01-06" -> LocalDate
    //
    // Strategy:
    //  - If value looks like offset/instant -> compare as Instant using TRY_CONVERT(datetimeoffset, col)
    //  - Else compare as LocalDateTime using TRY_CONVERT(datetime2, col)
    //
    // BETWEEN:
    //  - If both are date-only -> whole-day semantics [startDay, endDay+1) (end exclusive)
    //  - Else -> inclusive between (lo..hi)
    // ======================================================================

    private static Condition buildDateCondition(Field<?> dbField,
                                                PageRequest.Filter.Condition cond,
                                                String v,
                                                String vTo,
                                                List<String> values) {

        // IN/NOT_IN: we must choose one lane (Instant lane vs LocalDateTime lane).
        // We'll separate and prefer Instant lane if any values are instant/offset.
        if (cond == PageRequest.Filter.Condition.IN || cond == PageRequest.Filter.Condition.NOT_IN) {
            var vs = normalizeStrings(values);
            if (vs.isEmpty()) return null;

            boolean anyInstantLike = vs.stream().anyMatch(JooqFilterUtils::looksInstantLike);

            if (anyInstantLike) {
                Field<Instant> col = DSL.field("TRY_CONVERT(datetimeoffset, {0})", Instant.class, dbField);
                List<Instant> instants = vs.stream()
                        .map(JooqFilterUtils::parseInstantishToInstant)
                        .filter(x -> x != null)
                        .toList();
                return instants.isEmpty() ? null : applyInNotIn(col, cond, instants);
            } else {
                Field<LocalDateTime> col = DSL.field("TRY_CONVERT(datetime2, {0})", LocalDateTime.class, dbField);
                List<LocalDateTime> dts = vs.stream()
                        .map(JooqFilterUtils::parseLocalishToLocalDateTime)
                        .filter(x -> x != null)
                        .toList();
                return dts.isEmpty() ? null : applyInNotIn(col, cond, dts);
            }
        }

        // BETWEEN
        if (cond == PageRequest.Filter.Condition.BETWEEN) {
            if (looksDateOnly(v) && looksDateOnly(vTo)) {
                // Whole-day semantics (recommended for date-only UI):
                // col >= startDayStart AND col < (endDay + 1 day) start
                LocalDate d1 = parseLocalDate(v);
                LocalDate d2 = parseLocalDate(vTo);
                if (d1 == null || d2 == null) return null;

                LocalDate lo = d1.isBefore(d2) ? d1 : d2;
                LocalDate hi = d1.isBefore(d2) ? d2 : d1;

                LocalDateTime start = lo.atStartOfDay();
                LocalDateTime endExclusive = hi.plusDays(1).atStartOfDay();

                Field<LocalDateTime> col = DSL.field("TRY_CONVERT(datetime2, {0})", LocalDateTime.class, dbField);
                return col.ge(start).and(col.lt(endExclusive));
            }

            // Timestamp semantics:
            // If instant-like, use Instant lane; else LocalDateTime lane.
            if (looksInstantLike(v) || looksInstantLike(vTo)) {
                Instant i1 = parseInstantishToInstant(v);
                Instant i2 = parseInstantishToInstant(vTo);
                if (i1 == null || i2 == null) return null;

                Instant lo = i1.isBefore(i2) ? i1 : i2;
                Instant hi = i1.isBefore(i2) ? i2 : i1;

                Field<Instant> col = DSL.field("TRY_CONVERT(datetimeoffset, {0})", Instant.class, dbField);
                return col.between(lo, hi); // inclusive
            } else {
                LocalDateTime t1 = parseLocalishToLocalDateTime(v);
                LocalDateTime t2 = parseLocalishToLocalDateTime(vTo);
                if (t1 == null || t2 == null) return null;

                LocalDateTime lo = t1.isBefore(t2) ? t1 : t2;
                LocalDateTime hi = t1.isBefore(t2) ? t2 : t1;

                Field<LocalDateTime> col = DSL.field("TRY_CONVERT(datetime2, {0})", LocalDateTime.class, dbField);
                return col.between(lo, hi); // inclusive
            }
        }

        // Single-value comparisons
        if (looksInstantLike(v)) {
            Instant ins = parseInstantishToInstant(v);
            if (ins == null) return null;

            Field<Instant> col = DSL.field("TRY_CONVERT(datetimeoffset, {0})", Instant.class, dbField);
            return applyComparable(col, cond, ins);
        } else {
            LocalDateTime dt = parseLocalishToLocalDateTime(v);
            if (dt == null) return null;

            Field<LocalDateTime> col = DSL.field("TRY_CONVERT(datetime2, {0})", LocalDateTime.class, dbField);
            return applyComparable(col, cond, dt);
        }
    }

    // ======================================================================
    // Field lookup / allowlist
    // ======================================================================

    private static Field<?> fieldFromTable(Table<?> table, String fieldName) {
        Field<?> f = table.field(DSL.name(fieldName));
        if (f != null) return f;

        for (Field<?> candidate : table.fields()) {
            if (candidate.getName().equalsIgnoreCase(fieldName)) return candidate;
            if (candidate.getQualifiedName().last().equalsIgnoreCase(fieldName)) return candidate;
        }
        return null;
    }

    private static boolean isAllowed(String fieldName, Set<String> allowedFields) {
        if (allowedFields == null || allowedFields.isEmpty()) return true;
        for (String a : allowedFields) {
            if (a != null && a.equalsIgnoreCase(fieldName)) return true;
        }
        return false;
    }

    private static String trimToNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    private static List<String> normalizeStrings(List<String> values) {
        if (values == null) return List.of();
        return values.stream()
                .map(JooqFilterUtils::trimToNull)
                .filter(v -> v != null)
                .toList();
    }

    // ======================================================================
    // LIKE escaping
    // ======================================================================

    private static String escapeLike(String s) {
        return s.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }

    // ======================================================================
    // Condition helpers
    // ======================================================================

    private static <T> Condition applyInNotIn(Field<T> f, PageRequest.Filter.Condition cond, List<T> values) {
        return switch (cond) {
            case IN -> f.in(values);
            case NOT_IN -> f.notIn(values);
            default -> null;
        };
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static <T extends Comparable> Condition applyComparable(Field<T> f,
                                                                    PageRequest.Filter.Condition cond,
                                                                    T value) {
        return switch (cond) {
            case EQUALS -> f.eq(value);
            case NOT_EQUALS -> f.ne(value);
            case BEFORE -> f.lt(value);
            case AFTER -> f.gt(value);
            case ON_OR_BEFORE -> f.le(value);
            case ON_OR_AFTER -> f.ge(value);
            default -> null;
        };
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static <T extends Comparable> Condition applyBetweenInclusive(Field<T> f, T a, T b) {
        T lo = (a.compareTo(b) <= 0) ? a : b;
        T hi = (a.compareTo(b) <= 0) ? b : a;
        return f.between(lo, hi); // inclusive
    }

    // ======================================================================
    // Parsers
    // ======================================================================


    private static Boolean parseBoolean(String s) {
        if (s == null) return null;
        String v = s.trim().toLowerCase(Locale.ROOT);
        return switch (v) {
            case "1", "true", "t", "y", "yes" -> true;
            case "0", "false", "f", "n", "no" -> false;
            default -> null;
        };
    }

    private static BigDecimal parseBigDecimal(String s) {
        try {
            return new BigDecimal(s);
        } catch (Exception e) {
            return null;
        }
    }

    private static LocalDate parseLocalDate(String s) {
        try {
            return LocalDate.parse(s);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static LocalDateTime parseLocalDateTime(String s) {
        try {
            if (s.contains(" ")) return LocalDateTime.parse(s.replace(" ", "T"));
            return LocalDateTime.parse(s);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static OffsetDateTime parseOffsetDateTime(String s) {
        try {
            return OffsetDateTime.parse(s);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static Instant parseInstant(String s) {
        try {
            return Instant.parse(s);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // ----------- date format detection + conversions -----------

    /**
     * "Instant-like" if it ends with 'Z' or contains an explicit offset.
     * Examples:
     *  - 2020-01-06T23:14:00.000Z
     *  - 2020-01-06T23:14:00+00:00
     */
    private static boolean looksInstantLike(String s) {
        if (s == null) return false;
        String t = s.trim();
        if (t.endsWith("Z")) return true;
        // crude but effective offset detection: ...+HH:MM or ...-HH:MM
        int plus = t.lastIndexOf('+');
        int minus = t.lastIndexOf('-');
        int idx = Math.max(plus, minus);
        return idx > 10 && t.length() - idx >= 6 && t.charAt(idx + 3) == ':';
    }

    private static boolean looksDateOnly(String s) {
        if (s == null) return false;
        String t = s.trim();
        // yyyy-MM-dd
        return t.length() == 10 && t.charAt(4) == '-' && t.charAt(7) == '-';
    }

    /**
     * Parse an ISO string into Instant:
     *  - "....Z" -> Instant.parse
     *  - "....+00:00" -> OffsetDateTime.parse -> toInstant
     */
    private static Instant parseInstantishToInstant(String s) {
        if (s == null) return null;
        String t = s.trim();
        Instant ins = parseInstant(t);
        if (ins != null) return ins;

        OffsetDateTime odt = parseOffsetDateTime(t);
        return odt == null ? null : odt.toInstant();
    }

    /**
     * Parse a non-offset date value into LocalDateTime:
     *  - LocalDateTime strings parse directly
     *  - Date-only becomes start of day
     */
    private static LocalDateTime parseLocalishToLocalDateTime(String s) {
        if (s == null) return null;
        String t = s.trim();

        LocalDateTime ldt = parseLocalDateTime(t);
        if (ldt != null) return ldt;

        LocalDate ld = parseLocalDate(t);
        return ld == null ? null : ld.atStartOfDay();
    }
}
