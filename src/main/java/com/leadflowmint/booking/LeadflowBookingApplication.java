package com.leadflowmint.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan // picks up every @ConfigurationProperties record, like CorsProperties
public class LeadflowBookingApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeadflowBookingApplication.class, args);
    }
}
