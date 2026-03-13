package edu.mayo.lt.rtubackend.common.model;

import java.util.List;

public record PageRequest(
        int page,                 // 0-based
        int size,
        List<Sort> sorts,
        List<Filter> filters
) {
    public record Sort(String sortBy, SortOrder sortOrder) {
        public enum SortOrder { ASC, DESC }
    }
    public record Filter(String field, String value, String valueTo, List<String> values, ValueType valueType, Condition condition) {
        public enum Condition {
            // text
            STARTS_WITH, CONTAINS, NOT_CONTAINS, ENDS_WITH,

            // generic comparisons (works for numbers, booleans, dates, enums)
            EQUALS, NOT_EQUALS,

            // dates + numbers (and any Comparable)
            BEFORE,        // <
            AFTER,         // >
            BETWEEN,       // inclusive range by default

            // optional (often useful for date filters)
            ON_OR_BEFORE,  // <=
            ON_OR_AFTER,    // >=

            // set
            IN,             // value is in the provided list of values
            NOT_IN,         // value is not in the provided list of values
        }
        public enum ValueType {
            TEXT, NUMERIC, BOOLEAN, DATES
        }
    }

    public PageRequest {
        if (page < 0) page = 0;
        if (size <= 0) size = 25; // sensible default
        sorts = sorts == null ? List.of() : List.copyOf(sorts);
        filters = filters == null ? List.of() : List.copyOf(filters);
    }
}
