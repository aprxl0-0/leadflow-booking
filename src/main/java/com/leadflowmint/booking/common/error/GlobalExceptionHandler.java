package com.leadflowmint.booking.common.error;

import java.util.LinkedHashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * One place that decides what every error looks like.
 *
 * Without this, a crash anywhere returns Spring's default error (or a stack trace),
 * and every controller needs its own try/catch. With it, controllers stay thin:
 * they just throw, and this class answers with a consistent JSON body like
 *
 *   { "status": 400, "title": "Bad Request", "detail": "Some fields are missing or invalid.",
 *     "errors": { "customerEmail": "must be a well-formed email address" } }
 *
 * That shape is a web standard called Problem Details (RFC 9457).
 *
 * Extending ResponseEntityExceptionHandler means Spring's own errors
 * (wrong HTTP method, unreadable JSON, unknown URL...) also get the right
 * status code instead of falling into the catch-all 500 below.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /** @Valid failed on a request body: say which fields are wrong. */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers,
            HttpStatusCode status, WebRequest request) {

        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
            errors.putIfAbsent(fe.getField(), fe.getDefaultMessage());
        }

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Some fields are missing or invalid.");
        problem.setProperty("errors", errors);
        return ResponseEntity.badRequest().body(problem);
    }

    /** Our own errors: the status and message were chosen on purpose, so pass them through. */
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ProblemDetail> handleApi(ApiException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(ex.getStatus(), ex.getMessage());
        return ResponseEntity.status(ex.getStatus()).body(problem);
    }

    /**
     * Anything we didn't expect. Log the full details for us, but tell the
     * customer nothing internal. (The class project leaked raw 500s here.)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(Exception ex) {
        log.error("Unhandled error", ex);
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Something went wrong on our end. Please try again or call us.");
        return ResponseEntity.internalServerError().body(problem);
    }
}
