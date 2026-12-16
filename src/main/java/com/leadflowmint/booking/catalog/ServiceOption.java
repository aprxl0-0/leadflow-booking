package com.leadflowmint.booking.catalog;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** A bookable version of a service, e.g. "Small dog", $55, 60 minutes. One row in service_options. */
@Entity
@Table(name = "service_options")
public class ServiceOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) // many options belong to one service
    @JoinColumn(name = "service_id")
    private GroomingService service;

    private String name;
    private int priceCents;
    private int durationMinutes;
    private boolean active;
    private int sortOrder;

    protected ServiceOption() {}

    public Long getId() { return id; }
    public GroomingService getService() { return service; }
    public String getName() { return name; }
    public int getPriceCents() { return priceCents; }
    public int getDurationMinutes() { return durationMinutes; }
    public boolean isActive() { return active; }
    public int getSortOrder() { return sortOrder; }
}