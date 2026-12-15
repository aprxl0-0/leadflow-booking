package com.leadflowmint.booking.common.error;

import org.springframework.http.HttpStatus;

/**
 * Throw this from any service when something goes wrong that the customer
 * should hear about, with a message that is safe to show them.
 *
 *   throw new ApiException(HttpStatus.CONFLICT, "That time was just booked. Please pick another.");
 *
 * GlobalExceptionHandler turns it into a clean JSON error with the right status code.
 */
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
