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
 * Filter supports:
 *  - condition(): STARTS_WITH, CONTAINS, NOT_CONTAINS, ENDS_WITH, EQUALS, NOT_EQUALS (nullable)
 *  - valueType(): TEXT, NUMERIC, BOOLEAN, DATES (nullable)
 *
 * Behavior:
 *  - If condition() is null:
 *      - Strings: exact match for "phase"/"type", otherwise CONTAINS
 *      - Non-strings: EQUALS
 *
 *  - If valueType() is provided, it influences parsing / casting:
 *      - TEXT: treat value as text (string operators for string columns; eq/ne for non-string)
 *      - NUMERIC: parse as number; only EQUALS/NOT_EQUALS supported; if column is String, optionally cast column
 *      - BOOLEAN: parse as boolean; only EQUALS/NOT_EQUALS supported; if column is String, compare normalized text
 *      - DATES: parse as date/time; only EQUALS/NOT_EQUALS supported; supports LocalDate/LocalDateTime/OffsetDateTime/Instant,
 *              and can optionally parse date-only to LocalDateTime ranges if you want (not enabled by default).
 *
 * Unknown field or unparsable value => returns null (ignored).
 *
 */
public final class JooqFilterUtils {

    private JooqFilterUtils() {}


    /***
     *
     *  @param table jOOQ generated table (e.g., FORM_VIEW)
     *  @param filters list of filters
     *  @param allowedFields optional allow-list (case-insensitive). null/empty => allow all
     *
     */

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

        PageRequest.Filter.Condition cond = filter.condition();     // may be null
        PageRequest.Filter.ValueType vt = filter.valueType();       // may be null

        // Default condition when not provided
        PageRequest.Filter.Condition effectiveCond =
                (cond == null) ? PageRequest.Filter.Condition.EQUALS : cond;

        // -------------------- ValueType overrides --------------------

        if (vt == PageRequest.Filter.ValueType.NUMERIC) {
            if (!isEqNe(effectiveCond)) return null;

            BigDecimal num;
            try {
                num = new BigDecimal(v);
            } catch (Exception e) {
                return null;
            }

            if (Number.class.isAssignableFrom(t)) {
                Number n = parseNumber(v, (Class<? extends Number>) t);
                if (n == null) return null;
                return applyEqNe((Field) f, effectiveCond, n);
            }

            if (t == String.class) {
                Field<String> sf = (Field<String>) f;

                // NOTE: cast may error if column has non-numeric values. Switch to TRY_CONVERT if needed.
                Field<BigDecimal> casted = sf.cast(BigDecimal.class);
                return applyEqNe(casted, effectiveCond, num);

                // Safer alternative:
                // Field<BigDecimal> tryCasted =
                //     DSL.field("TRY_CONVERT(decimal(38,10), {0})", BigDecimal.class, sf);
                // return applyEqNe(tryCasted, effectiveCond, num);
            }

            return null;
        }

        if (vt == PageRequest.Filter.ValueType.BOOLEAN) {
            if (!isEqNe(effectiveCond)) return null;

            Boolean b = parseBoolean(v);
            if (b == null) return null;

            if (t == Boolean.class || t == boolean.class) {
                return applyEqNe((Field<Boolean>) f, effectiveCond, b);
            }

            if (t == String.class) {
                Field<String> sf = (Field<String>) f;
                String token = b ? "true" : "false";
                return applyEqNe(DSL.lower(sf), effectiveCond, token);
            }

            return null;
        }

        if (vt == PageRequest.Filter.ValueType.DATES) {
            if (!isEqNe(effectiveCond)) return null;

            if (t == LocalDate.class) {
                LocalDate d = parseLocalDate(v);
                return d == null ? null : applyEqNe((Field<LocalDate>) f, effectiveCond, d);
            }
            if (t == LocalDateTime.class) {
                LocalDateTime dt = parseLocalDateTime(v);
                return dt == null ? null : applyEqNe((Field<LocalDateTime>) f, effectiveCond, dt);
            }
            if (t == OffsetDateTime.class) {
                OffsetDateTime odt = parseOffsetDateTime(v);
                return odt == null ? null : applyEqNe((Field<OffsetDateTime>) f, effectiveCond, odt);
            }
            if (t == Instant.class) {
                Instant ins = parseInstant(v);
                return ins == null ? null : applyEqNe((Field<Instant>) f, effectiveCond, ins);
            }

            if (t == String.class) {
                Field<String> sf = (Field<String>) f;

                OffsetDateTime odt = parseOffsetDateTime(v);
                if (odt != null) {
                    Field<OffsetDateTime> col =
                            DSL.field("TRY_CONVERT(datetimeoffset, {0})", OffsetDateTime.class, sf);
                    return applyEqNe(col, effectiveCond, odt);
                }

                LocalDateTime ldt = parseLocalDateTime(v);
                if (ldt != null) {
                    Field<LocalDateTime> col =
                            DSL.field("TRY_CONVERT(datetime2, {0})", LocalDateTime.class, sf);
                    return applyEqNe(col, effectiveCond, ldt);
                }

                LocalDate ld = parseLocalDate(v);
                if (ld != null) {
                    Field<LocalDate> col =
                            DSL.field("TRY_CONVERT(date, {0})", LocalDate.class, sf);
                    return applyEqNe(col, effectiveCond, ld);
                }

                return null;
            }

            return null;
        }

        // ✅ Explicit TEXT handling (and null behaves like old “default”)
        if (vt == PageRequest.Filter.ValueType.TEXT) {
            // TEXT means: string operators only make sense on string columns.
            if (t == String.class) {
                Field<String> sf = (Field<String>) f;

                // If condition is missing, keep your original default behavior
                if (cond == null) {
                    if (isExactMatchStringField(sf)) return sf.eq(v);
                    return stringLike(sf, PageRequest.Filter.Condition.CONTAINS, v);
                }

                return switch (cond) {
                    case STARTS_WITH, CONTAINS, NOT_CONTAINS, ENDS_WITH -> stringLike(sf, cond, v);
                    case EQUALS -> sf.eq(v);
                    case NOT_EQUALS -> sf.ne(v);
                };
            }

            // Non-string column + TEXT: only allow eq/ne (compare stringified DB value is DB-specific).
            // Safer to just reject non-eq/ne here.
            if (!isEqNe(effectiveCond)) return null;

            // For eq/ne against non-string columns, we try the typed path first (if it matches), else ignore.
            // (Example: valueType=TEXT but field is enum -> allow EQUALS by parsing enum names)
            if (t.isEnum()) {
                Object ev = parseEnumIgnoreCase((Class<? extends Enum>) t, v);
                return ev == null ? null : applyEqNe((Field) f, effectiveCond, ev);
            }

            // Otherwise: reject to avoid implicit CASTs or surprising semantics
            return null;
        }

        // -------------------- Normal behavior when valueType is null --------------------

        // ---------- Strings ----------
        if (t == String.class) {
            Field<String> sf = (Field<String>) f;

            if (cond == null) {
                if (isExactMatchStringField(sf)) return sf.eq(v);
                return stringLike(sf, PageRequest.Filter.Condition.CONTAINS, v);
            }

            return switch (cond) {
                case STARTS_WITH, CONTAINS, NOT_CONTAINS, ENDS_WITH -> stringLike(sf, cond, v);
                case EQUALS -> sf.eq(v);
                case NOT_EQUALS -> sf.ne(v);
            };
        }

        // ---------- Booleans ----------
        if (t == Boolean.class || t == boolean.class) {
            Boolean b = parseBoolean(v);
            if (b == null) return null;
            return applyEqNe((Field<Boolean>) f, cond, b);
        }

        // ---------- Numbers ----------
        if (Number.class.isAssignableFrom(t)) {
            Number n = parseNumber(v, (Class<? extends Number>) t);
            if (n == null) return null;
            return applyEqNe((Field) f, cond, n);
        }

        // ---------- Dates / Times ----------
        if (t == LocalDate.class) {
            LocalDate d = parseLocalDate(v);
            return d == null ? null : applyEqNe((Field<LocalDate>) f, cond, d);
        }
        if (t == LocalDateTime.class) {
            LocalDateTime dt = parseLocalDateTime(v);
            return dt == null ? null : applyEqNe((Field<LocalDateTime>) f, cond, dt);
        }
        if (t == OffsetDateTime.class) {
            OffsetDateTime odt = parseOffsetDateTime(v);
            return odt == null ? null : applyEqNe((Field<OffsetDateTime>) f, cond, odt);
        }
        if (t == Instant.class) {
            Instant ins = parseInstant(v);
            return ins == null ? null : applyEqNe((Field<Instant>) f, cond, ins);
        }

        // ---------- Enums ----------
        if (t.isEnum()) {
            Object ev = parseEnumIgnoreCase((Class<? extends Enum>) t, v);
            if (ev == null) return null;
            return applyEqNe((Field) f, cond, ev);
        }

        return null;
    }

    // -------------------- field lookup --------------------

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

    // -------------------- string helpers --------------------

    private static Condition stringLike(Field<String> f, PageRequest.Filter.Condition cond, String value) {
        return switch (cond) {
            case STARTS_WITH -> f.like(escapeLike(value) + "%", '!');
            case ENDS_WITH -> f.like("%" + escapeLike(value), '!');
            case CONTAINS -> f.like("%" + escapeLike(value) + "%", '!');
            case NOT_CONTAINS -> f.notLike("%" + escapeLike(value) + "%", '!');
            default -> null;
        };
    }

    private static String escapeLike(String s) {
        return s.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }

    private static boolean isExactMatchStringField(Field<String> f) {
        String n = f.getName();
        return n.equalsIgnoreCase("phase")
                || n.equalsIgnoreCase("type")
                || n.equalsIgnoreCase("Type");
    }

    // -------------------- eq/ne helpers --------------------

    private static boolean isEqNe(PageRequest.Filter.Condition c) {
        return c == PageRequest.Filter.Condition.EQUALS || c == PageRequest.Filter.Condition.NOT_EQUALS;
    }

    private static <T> Condition applyEqNe(Field<T> f, PageRequest.Filter.Condition cond, T value) {
        if (cond == null || cond == PageRequest.Filter.Condition.EQUALS) return f.eq(value);
        if (cond == PageRequest.Filter.Condition.NOT_EQUALS) return f.ne(value);
        return null;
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

    private static <E extends Enum<E>> E parseEnumIgnoreCase(Class<E> enumType, String raw) {
        for (E e : enumType.getEnumConstants()) {
            if (e.name().equalsIgnoreCase(raw)) return e;
        }
        return null;
    }
}
