package com.leadflowmint.booking.common.error;

import org.springframework.http.HttpStatus;

/** Shortcut for 404s, e.g. a booking page for a groomer slug that doesn't exist. */
public class NotFoundException extends ApiException {

    public NotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
