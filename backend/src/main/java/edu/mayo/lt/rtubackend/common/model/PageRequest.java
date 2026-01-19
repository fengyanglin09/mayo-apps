package edu.mayo.lt.rtubackend.common.model;

import java.util.List;

public record PageRequest(
        int page,                 // 0-based
        int size,
        List<Sort> sorts,
        List<Filter> filters
) {
    public record Sort(String sortBy, String sortOrder) {}   // asc|desc
    public record Filter(String field, String value) {}

    public PageRequest {
        if (page < 0) page = 0;
        if (size <= 0) size = 25; // sensible default
        sorts = sorts == null ? List.of() : List.copyOf(sorts);
        filters = filters == null ? List.of() : List.copyOf(filters);
    }
}
