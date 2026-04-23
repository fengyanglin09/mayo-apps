package edu.mayo.lt.rtubackend.integration.mail.template;


import lombok.Builder;

import java.time.Instant;
import java.util.Map;



/**
 *
 *
 * example details
 *
 * for SFTP:
 *  Map.of(
 *     "fileName", fileName,
 *     "processingPath", processingPath
 *  )
 *
 * for database:
 * Map.of(
 *     "table", "phase",
 *     "operation", "insert"
 * )
 *
 * for Graph API:
 * Map.of(
 *     "lanId", lanId,
 *     "endpoint", "/users"
 * )
 *
 *
 * */
@Builder(toBuilder = true)
public record ExceptionAlertContext(
        String application,
        String environment,
        String component,
        String severity,
        String title,
        String summary,
        String traceId, //this is the thread number, useful to search in the log for it
        String host, //this current deployed cloud run revision, "K_REVISION" is injected by gcp
        Instant timestamp,
        Throwable exception,
        Map<String, String> details
) {
}
