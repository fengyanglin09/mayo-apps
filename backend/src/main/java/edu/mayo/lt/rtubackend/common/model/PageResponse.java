package edu.mayo.lt.rtubackend.common.model;

import java.util.List;


/**
 * How it’s used (JPA example)
 * Page<AppEntity> page = appRepository.findAll(pageable);
 *
 * List<AppResponse> items = page.getContent().stream()
 *     .map(mapper::toResponse)
 *     .toList();
 *
 * return PageResponse.of(
 *     items,
 *     page.getNumber(),
 *     page.getSize(),
 *     page.getTotalElements()
 * );
 *
 * How it’s used (jOOQ example)
 *
 * long total = dao.countApps(filters);
 * List<AppResponse> items = dao.findApps(filters, page, size);
 *
 * return PageResponse.of(items, page, size, total);
 *
 *
 * */


public record PageResponse<T>(
        List<T> items,
        PageMeta meta
) {

    public record Sort(
            String sortBy,
            String sortOrder // 'asc' | 'desc'
    ){}

    public record Filter(
            String field,
            String value
    ){}

    public record PageMeta(
            int page,          // 0-based
            int size,
            long totalItems,
            int totalPages,
            boolean hasNext,
            boolean hasPrevious,
            List<Sort> sorts,
            List<Filter> filters
    ) {}

    public static <T> PageResponse<T> of(
            List<T> items,
            int page,
            int size,
            long totalItems,
            List<Sort> sorts,
            List<Filter> filters
            ) {
        int totalPages = size <= 0 ? 0 : (int) Math.ceil((double) totalItems / (double) size);
        boolean hasPrevious = page > 0;
        boolean hasNext = page + 1 < totalPages;

        return new PageResponse<>(
                items,
                new PageMeta(page, size, totalItems, totalPages, hasNext, hasPrevious, sorts, filters)
        );
    }
}
