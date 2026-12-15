package com.leadflowmint.booking.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Same idea as the class project's CorsConfig, with two fixes:
 * 1. No more "*". Only the sites listed in CORS_ALLOWED_ORIGINS can call the API from a browser.
 * 2. The list comes from config, so changing it never needs a code change.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    private final CorsProperties cors;

    public CorsConfig(CorsProperties cors) {
        this.cors = cors;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(cors.allowedOrigins().toArray(String[]::new))
                .allowedMethods("GET", "POST", "OPTIONS")
                .allowedHeaders("Content-Type")
                .maxAge(3600); // browser can cache the preflight answer for an hour
    }
}
