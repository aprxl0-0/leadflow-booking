package com.leadflowmint.booking.config;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Binds app.cors.* from application.properties into a typed object.
 *
 * app.cors.allowed-origins=https://a.com,https://b.com
 * becomes allowedOrigins = ["https://a.com", "https://b.com"].
 *
 * Phase 4 replaces this single list with each groomer's own domains from the database.
 */
@ConfigurationProperties(prefix = "app.cors")
public record CorsProperties(List<String> allowedOrigins) {

    public CorsProperties {
        allowedOrigins = allowedOrigins == null ? List.of() : List.copyOf(allowedOrigins);
    }
}
