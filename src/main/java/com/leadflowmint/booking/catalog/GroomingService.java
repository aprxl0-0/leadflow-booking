package com.leadflowmint.booking.catalog;

import com.leadflowmint.booking.business.Business;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Something a groomer offers, e.g. "Full Groom". One row in the services table. */
@Entity
@Table(name = "services")
public class GroomingService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) // many services belong to one business
    @JoinColumn(name = "business_id")
    private Business business;

    private String name;
    private String description;
    private boolean active;
    private int sortOrder;

    protected GroomingService() {}

    public Long getId() { return id; }
    public Business getBusiness() { return business; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public boolean isActive() { return active; }
    public int getSortOrder() { return sortOrder; }
}