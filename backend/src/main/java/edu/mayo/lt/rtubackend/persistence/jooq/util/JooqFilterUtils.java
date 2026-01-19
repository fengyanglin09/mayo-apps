package edu.mayo.lt.rtubackend.persistence.jooq.util;

import edu.mayo.lt.rtubackend.common.model.PageRequest;
import org.jooq.Condition;
import org.jooq.Field;
import org.jooq.Table;
import org.jooq.impl.DSL;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static org.jooq.impl.DSL.noCondition;

/**
 * Generic filter builder that is SQL Server friendly (no ILIKE).
 *
 * Default behavior (no operator in Filter):
 *  - String:
 *      - If field is "phase" or "type" (or "Type"): exact match (eq)
 *      - Otherwise: contains (LIKE %value%) with LIKE escaping
 *  - Number/Boolean/Date/Time/Enum: eq
 *
 * Unknown field or unparsable value => returns null.
 *
 * Note: This does NOT rely on likeIgnoreCase() to avoid SQL Server 'ILIKE' issues.
 * Case sensitivity is controlled by SQL Server collation. If you need forced CI search,
 * use the optional LOWER-based branch in stringContains(...).
 */
public final class JooqFilterUtils {

    private JooqFilterUtils() {}

    /** AND all filters together. Returns noCondition() if filters is null/empty or all invalid. */
    public static Condition andAll(
            Table<?> table,
            List<PageRequest.Filter> filters,
            Set<String> allowedFields
    ) {
        Condition c = noCondition();
        if (table == null || filters == null || filters.isEmpty()) return c;

        for (var f : filters) {
            Condition one = toCondition(table, f, allowedFields);
            if (one != null) c = c.and(one);
        }
        return c;
    }

    /** Convert one Filter to a Condition (or null if invalid). */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static Condition toCondition(
            Table<?> table,
            PageRequest.Filter filter,
            Set<String> allowedFields
    ) {
        if (table == null || filter == null) return null;
        if (filter.field() == null || filter.field().isBlank()) return null;

        String fieldName = filter.field().trim();
        if (!isAllowed(fieldName, allowedFields)) return null;

        String raw = filter.value();
        if (raw == null || raw.isBlank()) return null;
        String v = raw.trim();

        Field<?> f = fieldFromTable(table, fieldName);
        if (f == null) return null;

        Class<?> t = f.getType();

        // ---------- Strings ----------
        if (t == String.class) {
            Field<String> sf = (Field<String>) f;

            // Common "dimension" fields usually want exact match, not contains.
            // Adjust this list to what your API expects.
            if (isExactMatchStringField(sf)) {
                return sf.eq(v);
            }

            // Contains using SQL Server friendly LIKE (no ILIKE)
            return stringContains(sf, v);
        }

        // ---------- Booleans ----------
        if (t == Boolean.class || t == boolean.class) {
            Boolean b = parseBoolean(v);
            if (b == null) return null;
            return ((Field<Boolean>) f).eq(b);
        }

        // ---------- Numbers ----------
        if (Number.class.isAssignableFrom(t)) {
            Number n = parseNumber(v, (Class<? extends Number>) t);
            if (n == null) return null;
            return ((Field) f).eq(n);
        }

        // ---------- Dates / Times ----------
        if (t == LocalDate.class) {
            LocalDate d = parseLocalDate(v);
            return d == null ? null : ((Field<LocalDate>) f).eq(d);
        }

        if (t == LocalDateTime.class) {
            LocalDateTime dt = parseLocalDateTime(v);
            return dt == null ? null : ((Field<LocalDateTime>) f).eq(dt);
        }

        if (t == OffsetDateTime.class) {
            OffsetDateTime odt = parseOffsetDateTime(v);
            return odt == null ? null : ((Field<OffsetDateTime>) f).eq(odt);
        }

        if (t == Instant.class) {
            Instant ins = parseInstant(v);
            return ins == null ? null : ((Field<Instant>) f).eq(ins);
        }

        // ---------- Enums ----------
        if (t.isEnum()) {
            Object ev = parseEnumIgnoreCase((Class<? extends Enum>) t, v);
            if (ev == null) return null;
            return ((Field) f).eq(ev);
        }

        // Fallback: unknown types -> ignore filter
        return null;
    }

    // -------------------- field lookup --------------------

    private static Field<?> fieldFromTable(Table<?> table, String fieldName) {
        // Prefer identifier lookup first
        Field<?> f = table.field(DSL.name(fieldName));
        if (f != null) return f;

        // Fallback: case-insensitive scan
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

    // -------------------- string helpers (SQL Server friendly) --------------------

    /**
     * SQL Server-friendly contains.
     * Uses LIKE with escaping. Case sensitivity depends on DB collation.
     *
     * If you MUST force case-insensitive regardless of collation, uncomment the LOWER branch.
     */
    private static Condition stringContains(Field<String> f, String value) {
        String pattern = "%" + escapeLike(value) + "%";

        // Works on SQL Server. Uses DB collation rules for case-sensitivity.
        return f.like(pattern, '!');

        // If you need forced case-insensitive search regardless of collation:
        // String v = value.toLowerCase(Locale.ROOT);
        // return lower(f).like("%" + escapeLike(v) + "%", '!');
    }

    /** Escape LIKE special chars %, _, and the escape char itself (!). */
    private static String escapeLike(String s) {
        return s.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }

    /** Fields that should be eq() instead of contains(). Customize to your API. */
    private static boolean isExactMatchStringField(Field<String> f) {
        String n = f.getName();
        return n.equalsIgnoreCase("phase")
                || n.equalsIgnoreCase("type")
                || n.equalsIgnoreCase("Type");
    }

    // -------------------- parsers --------------------

    private static Boolean parseBoolean(String s) {
        String v = s.trim().toLowerCase(Locale.ROOT);
        return switch (v) {
            case "1", "true", "t", "y", "yes" -> true;
            case "0", "false", "f", "n", "no" -> false;
            default -> null;
        };
    }

    private static Number parseNumber(String s, Class<? extends Number> target) {
        try {
            if (target == Integer.class) return Integer.valueOf(s);
            if (target == Long.class) return Long.valueOf(s);
            if (target == Short.class) return Short.valueOf(s);
            if (target == Byte.class) return Byte.valueOf(s);
            if (target == Double.class) return Double.valueOf(s);
            if (target == Float.class) return Float.valueOf(s);
            if (target == BigDecimal.class) return new BigDecimal(s);
            if (target == BigInteger.class) return new BigInteger(s);

            // safe fallback
            return new BigDecimal(s);
        } catch (Exception e) {
            return null;
        }
    }

    private static LocalDate parseLocalDate(String s) {
        try {
            return LocalDate.parse(s); // ISO yyyy-MM-dd
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static LocalDateTime parseLocalDateTime(String s) {
        try {
            // accept "yyyy-MM-dd HH:mm:ss" and ISO "yyyy-MM-ddTHH:mm:ss"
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

    private static <E extends Enum<E>> E parseEnumIgnoreCase(Class<E> enumType, String raw) {
        for (E e : enumType.getEnumConstants()) {
            if (e.name().equalsIgnoreCase(raw)) return e;
        }
        return null;
    }
}
