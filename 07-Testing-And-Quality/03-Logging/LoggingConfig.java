// LoggingConfig.java — 07-Testing-And-Quality/03-Logging
// Concept: SLF4J logging levels, MDC (Mapped Diagnostic Context), and best practices
// Module: 07-Testing-And-Quality
//
// SLF4J (Simple Logging Facade for Java) is the standard logging API.
// It decouples your code from the logging implementation (Logback, Log4j2, etc.).
//
// Log levels (lowest → highest severity):
//   TRACE → DEBUG → INFO → WARN → ERROR
// Only messages at or above the configured level are written.

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

public class LoggingConfig {

    // Best practice: one logger per class, named after the class
    private static final Logger log = LoggerFactory.getLogger(LoggingConfig.class);

    static void processOrder(String orderId, String userId) {
        // MDC (Mapped Diagnostic Context) adds key-value pairs to every log line
        // in the current thread — great for correlating logs across a request
        MDC.put("orderId", orderId);
        MDC.put("userId",  userId);

        try {
            log.info("Processing order");  // MDC values appear in the log output

            if (orderId == null) {
                log.warn("Order ID is null — skipping");
                return;
            }

            log.debug("Validating order details for {}", orderId);  // {} = placeholder
            // ... business logic ...
            log.info("Order {} completed successfully", orderId);

        } catch (Exception e) {
            // Always log the exception object as the last argument — SLF4J prints the stack trace
            log.error("Failed to process order {}", orderId, e);
        } finally {
            MDC.clear();  // always clear MDC to avoid leaking context to other requests
        }
    }

    public static void main(String[] args) {
        // --- Log level examples ---
        log.trace("TRACE: very detailed diagnostic info (usually disabled in production)");
        log.debug("DEBUG: useful during development and debugging");
        log.info("INFO:  normal application events (startup, shutdown, key operations)");
        log.warn("WARN:  something unexpected but recoverable happened");
        log.error("ERROR: something failed and needs attention");

        // --- Parameterized logging (preferred over string concatenation) ---
        // BAD:  log.info("User " + userId + " logged in");  // string built even if INFO disabled
        // GOOD: log.info("User {} logged in", userId);      // string built only if INFO enabled
        String userId = "user-42";
        log.info("User {} logged in from {}", userId, "192.168.1.1");

        // --- Processing with MDC ---
        processOrder("ORD-001", "user-42");
        processOrder(null,      "user-99");

        // --- Conditional logging for expensive operations ---
        if (log.isDebugEnabled()) {
            // Only compute this expensive string if DEBUG is enabled
            String expensiveDetails = "detail-" + System.nanoTime();
            log.debug("Expensive details: {}", expensiveDetails);
        }
    }
}
