package edu.mayo.lt.rtubackend.integration.mail.template;


import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;

@Service
public class EmailTemplateService {

    /**
     *
     * [RTU PROD] SFTP Processing Failure
     * [RTU DEV] Database Insert Failed
     * [RTU TEST] Graph API Failure
     *
     * */
    public String buildSubject(ExceptionAlertContext ctx){
        return "[%s %s] %s"
                .formatted(
                        ctx.application(),
                        ctx.environment(),
                        ctx.title()
                );
    }

    public String buildExceptionHtmlBody(ExceptionAlertContext ctx) {
        return  """
                    <html>
                    <body style="font-family: Arial, sans-serif; font-size: 14px; color: #333;">
        
                        <h2 style="color: #b00020;">%s</h2>
        
                        <p>%s</p>
        
                        <hr/>
        
                        <h3>System Information</h3>
                        %s
        
                        <h3>Additional Details</h3>
                        %s
        
                        <h3>Exception</h3>
                        <table style="border-collapse: collapse;">
                            <tr><td><b>Type</b></td><td>%s</td></tr>
                            <tr><td><b>Message</b></td><td>%s</td></tr>
                        </table>
        
                        <h3>Stack Trace</h3>
                        <pre style="background:#f5f5f5; padding:12px; border:1px solid #ddd;">%s</pre>
        
                    </body>
                    </html>
                """.formatted(
                ctx.title(),
                ctx.summary(),
                buildSystemInfoTable(ctx),
                buildDetailsTable(ctx.details()),
                ctx.exception().getClass().getName(),
                safeMessage(ctx.exception()),
                getStackTrace(ctx.exception())
        );
    }

    private String buildSystemInfoTable(ExceptionAlertContext ctx) {
        return """
            <table style="border-collapse: collapse;">
                <tr><td><b>Application</b></td><td>%s</td></tr>
                <tr><td><b>Environment</b></td><td>%s</td></tr>
                <tr><td><b>Component</b></td><td>%s</td></tr>
                <tr><td><b>Severity</b></td><td>%s</td></tr>
                <tr><td><b>Trace ID</b></td><td>%s</td></tr>
                <tr><td><b>Host</b></td><td>%s</td></tr>
                <tr><td><b>Timestamp</b></td><td>%s</td></tr>
            </table>
            """.formatted(
                ctx.application(),
                ctx.environment(),
                ctx.component(),
                ctx.severity(),
                ctx.traceId(),
                ctx.host(),
                ctx.timestamp()
        );
    }

    private String buildDetailsTable(Map<String, String> details) {
        if(details == null || details.isEmpty()) {
            return "<p>No additional details.</p>";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<table style='border-collapse: collapse;'>");

        for(Map.Entry<String, String> entry: details.entrySet()) {
            sb.append(
                    """
                    <tr>
                        <td><b>%s</b></td>
                        <td>%s</td>
                    </tr>
                    """.formatted(entry.getKey(), entry.getValue()));

        }

        sb.append("</table>");
        return sb.toString();
    }

    private String getStackTrace(Throwable ex) {
        StringWriter sw = new StringWriter();
        ex.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }

    private String safeMessage(Throwable ex) {
        return ex.getMessage() == null ? "No message" : ex.getMessage();
    }

}
