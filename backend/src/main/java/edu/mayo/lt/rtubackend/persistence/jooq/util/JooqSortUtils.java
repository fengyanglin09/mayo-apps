package edu.mayo.lt.rtubackend.persistence.jooq.util;

import edu.mayo.lt.rtubackend.common.model.PageRequest;
import org.jooq.Field;
import org.jooq.SortField;
import org.jooq.Table;
import org.jooq.impl.DSL;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static org.jooq.impl.DSL.inline;
import static org.jooq.impl.DSL.when;

public final class JooqSortUtils {

    private JooqSortUtils() {}

    public enum NullsPolicy {
        LAST,
        FIRST
    }

    /**
     * Build ORDER BY SortFields for a table from API sorts.
     *
     * - Works with jOOQ OSS + SQL Server by avoiding NULLS LAST/FIRST syntax.
     * - Supports compound sorting in provided order.
     * - Unknown fields are ignored (or you can choose to throw).
     *
     * @param table jOOQ generated table (e.g., FORM_VIEW)
     * @param sorts list of (sortBy, sortOrder)
     * @param allowedFields optional allow-list (case-insensitive). null/empty => allow all
     * @param nullsPolicy FIRST or LAST (SQL Server emulation via CASE)
     * @param defaultOrder if sorts is empty/invalid, use this fallback (may be empty)
     * @param tieBreaker optional stable tie-breaker (e.g., FORM_VIEW.ID.desc()). may be null
     */
    public static List<SortField<?>> toOrderBy(
            Table<?> table,
            List<PageRequest.Sort> sorts,
            Set<String> allowedFields,
            NullsPolicy nullsPolicy,
            List<SortField<?>> defaultOrder,
            SortField<?> tieBreaker
    ) {
        Objects.requireNonNull(table, "table must not be null");

        List<SortField<?>> orderBy = new ArrayList<>();
        sorts = Objects.requireNonNullElse(sorts, List.of());

        for (PageRequest.Sort s : sorts) {
            if (s == null || s.sortBy() == null || s.sortBy().isBlank()) continue;

            String sortBy = s.sortBy().trim();
            if (!isAllowed(sortBy, allowedFields)) continue;

            Field<?> f = fieldFromTable(table, sortBy);
            if (f == null) continue;

            boolean desc = s.sortOrder() != null && s.sortOrder().equalsIgnoreCase("desc");

            // Add SQL Server-friendly null ordering + actual value ordering
            orderBy.addAll(sqlServerNullsOrder(f, nullsPolicy));
            orderBy.add(desc ? f.desc() : f.asc());
        }

        // If caller didn't provide sorts or all were invalid, use defaults
        if (orderBy.isEmpty() && defaultOrder != null) {
            orderBy.addAll(defaultOrder);
        }

        // Always add a tie-breaker for stable pagination if provided
        if (tieBreaker != null) {
            orderBy.add(tieBreaker);
        }

        return orderBy;
    }

    /**
     * Convenience: produce a default "nulls last + DESC" for a field.
     * Useful when building defaultOrder.
     */
    public static List<SortField<?>> defaultNullsLastDesc(Field<?> f) {
        return List.of(
                // nulls last
                when(f.isNull(), inline(1)).otherwise(inline(0)).asc(),
                // value desc
                f.desc()
        );
    }

    /**
     * Convenience: produce a default "nulls last + ASC" for a field.
     */
    public static List<SortField<?>> defaultNullsLastAsc(Field<?> f) {
        return List.of(
                when(f.isNull(), inline(1)).otherwise(inline(0)).asc(),
                f.asc()
        );
    }

    // --------------------- internals ---------------------

    private static boolean isAllowed(String fieldName, Set<String> allowedFields) {
        if (allowedFields == null || allowedFields.isEmpty()) return true;
        for (String a : allowedFields) {
            if (a != null && a.equalsIgnoreCase(fieldName)) return true;
        }
        return false;
    }

    private static Field<?> fieldFromTable(Table<?> table, String fieldName) {
        // Try exact identifier lookup first
        Field<?> f = table.field(DSL.name(fieldName));
        if (f != null) return f;

        // Fallback: case-insensitive search across table fields
        for (Field<?> candidate : table.fields()) {
            if (candidate.getName().equalsIgnoreCase(fieldName)) return candidate;
            if (candidate.getQualifiedName().last().equalsIgnoreCase(fieldName)) return candidate;
        }
        return null;
    }

    /**
     * SQL Server doesn't support "NULLS FIRST/LAST" syntax.
     * We emulate using CASE in ORDER BY:
     *
     *  NULLS LAST:  ORDER BY CASE WHEN f IS NULL THEN 1 ELSE 0 END ASC
     *  NULLS FIRST: ORDER BY CASE WHEN f IS NULL THEN 0 ELSE 1 END ASC
     */
    private static List<SortField<?>> sqlServerNullsOrder(Field<?> f, NullsPolicy policy) {
        SortField<Integer> nullRank = switch (policy) {
            case LAST ->
                    when(f.isNull(), inline(1)).otherwise(inline(0)).asc();
            case FIRST ->
                    when(f.isNull(), inline(0)).otherwise(inline(1)).asc();
        };

        return List.of(nullRank);
    }
}

