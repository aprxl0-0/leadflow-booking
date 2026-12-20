package com.leadflowmint.booking.catalog;

import java.util.List;

/** The JSON we send back: a groomer's name, their services, and each service's options. */
public record MenuResponse(String business, List<ServiceItem> services) {

    public record ServiceItem(Long id, String name, String description, List<OptionItem> options) {}

    public record OptionItem(Long id, String name, int priceCents, int durationMinutes) {}
}