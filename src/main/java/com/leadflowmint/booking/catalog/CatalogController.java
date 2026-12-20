package com.leadflowmint.booking.catalog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CatalogController {

    private final CatalogService catalog;

    public CatalogController(CatalogService catalog) {
        this.catalog = catalog;
    }

    // {slug} is a blank in the URL: /api/happy-tails/services -> slug = "happy-tails"
    @GetMapping("/api/{slug}/services")
    public MenuResponse getServices(@PathVariable String slug) {
        return catalog.getMenu(slug);
    }
}