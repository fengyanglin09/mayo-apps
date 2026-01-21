package edu.mayo.lt.rtubackend.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * For Cloud Run / distributed tracing, you may already have a trace id from logging.
     * If you don't, this gracefully returns null.
     *
     * The traceId is used to track a single request as it flows through multiple servers or services in a distributed system.
     * It helps you correlate all logs and responses related to that specific request, even if different servers handle different parts of the process.
     * This is useful for debugging and tracing the lifecycle of a request across your entire system.
     *
     */
    private String traceId() {
        // Use whatever your logging setup uses, e.g. "traceId" in MDC
        return MDC.get("traceId");
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(NotFoundException ex, HttpServletRequest req) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
    }

    @ExceptionHandler({ForbiddenException.class, AccessDeniedException.class})
    public ResponseEntity<ApiError> handleForbidden(RuntimeException ex, HttpServletRequest req) {
        return build(HttpStatus.FORBIDDEN, ex.getMessage(), req, null);
    }

    /**
     * Business rule validation (your own ValidationException)
     */
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiError> handleBusinessValidation(ValidationException ex, HttpServletRequest req) {
        return build(HttpStatus.BAD_REQUEST, ex.getMessage(), req, null);
    }

    /**
     * Bean Validation on @RequestBody DTOs: @Valid failures
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgNotValid(MethodArgumentNotValidException ex, HttpServletRequest req) {
        List<ApiError.ApiFieldError> fields = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toFieldError)
                .toList();

        String message = "Validation failed for request body";
        return build(HttpStatus.BAD_REQUEST, message, req, fields);
    }

    /**
     * Bean Validation on @RequestParam / @PathVariable via @Validated:
     * e.g. @RequestParam @Min(1) int page
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiError> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest req) {
        // You can parse propertyPath if you want more structured output.
        // Keeping it simple and consistent:
        String message = "Validation failed for request parameters";
        return build(HttpStatus.BAD_REQUEST, message + ": " + ex.getMessage(), req, null);
    }

    /**
     * JSON parse errors, wrong types, malformed request body, etc.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
        return build(HttpStatus.BAD_REQUEST, "Malformed JSON request", req, null);
    }

    /**
     * If you throw Spring's built-in ErrorResponseException (or subclasses),
     * handle it consistently.
     */
    @ExceptionHandler(ErrorResponseException.class)
    public ResponseEntity<ApiError> handleErrorResponseException(ErrorResponseException ex, HttpServletRequest req) {
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());
        String message = safeMessage(ex);
        return build(status, message, req, null);
    }

    /**
     * Catch-all: keep message generic (don't leak internals).
     * Log the real exception in your logs.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleUnexpected(Exception ex, HttpServletRequest req) {
        // In real apps: log ex with stack trace here.
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected server error", req, null);
    }

    private ResponseEntity<ApiError> build(
            HttpStatus status,
            String message,
            HttpServletRequest req,
            List<ApiError.ApiFieldError> fieldErrors
    ) {
        ApiError body = new ApiError(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                req.getRequestURI(),
                traceId(),
                (fieldErrors == null || fieldErrors.isEmpty()) ? null : fieldErrors
        );
        return ResponseEntity.status(status).body(body);
    }

    private ApiError.ApiFieldError toFieldError(FieldError fe) {
        // fe.getField() is the DTO field name
        // fe.getDefaultMessage() is your @NotBlank message, etc.
        return new ApiError.ApiFieldError(fe.getField(), fe.getDefaultMessage());
    }

    private String safeMessage(ErrorResponseException ex) {
        // Prefer ProblemDetail title/detail if present; avoid leaking raw causes
        ProblemDetail pd = ex.getBody();
        if (pd != null) {
            if (pd.getDetail() != null && !pd.getDetail().isBlank()) return pd.getDetail();
            if (pd.getTitle() != null && !pd.getTitle().isBlank()) return pd.getTitle();
        }
        return "Request failed";
    }
}
