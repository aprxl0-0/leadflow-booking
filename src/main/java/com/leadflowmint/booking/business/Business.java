package com.leadflowmint.booking.business;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** One groomer. Each object of this class is one row in the businesses table. */
@Entity
@Table(name = "businesses")
public class Business {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL picks the id (AUTO_INCREMENT)
    private Long id;

    private String slug;
    private String name;
    private boolean active;

    protected Business() {} // Hibernate needs an empty constructor to build objects from rows

    public Long getId() { return id; }
    public String getSlug() { return slug; }
    public String getName() { return name; }
    public boolean isActive() { return active; }
}