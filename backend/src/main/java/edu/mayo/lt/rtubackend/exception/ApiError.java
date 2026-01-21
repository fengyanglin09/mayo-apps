package edu.mayo.lt.rtubackend.exception;

import java.time.Instant;
import java.util.List;

public record ApiError(
        Instant timestamp,
        int status,
        String error,       // "Bad Request", "Not Found", ...
        String message,     // human-readable summary
        String path,        // request URI
        String traceId,     // correlation id (from MDC or request header)
        List<ApiFieldError> fieldErrors // null/empty if not validation-related
) {
    public record ApiFieldError(
            String field,
            String message
    ) {}
}
