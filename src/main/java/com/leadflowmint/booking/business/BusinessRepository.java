package com.leadflowmint.booking.business;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BusinessRepository extends JpaRepository<Business, Long> {

    // Spring writes the SQL from the method name: WHERE slug = ? AND active = true
    Optional<Business> findBySlugAndActiveTrue(String slug);
}