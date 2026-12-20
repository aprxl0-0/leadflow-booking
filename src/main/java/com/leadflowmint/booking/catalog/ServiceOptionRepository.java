package com.leadflowmint.booking.catalog;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ServiceOptionRepository extends JpaRepository<ServiceOption, Long> {

    /** Everything one groomer currently offers, in menu order. */
    @Query("""
            select o from ServiceOption o
            join fetch o.service s
            where s.business.id = :businessId
              and s.active = true
              and o.active = true
            order by s.sortOrder, s.id, o.sortOrder, o.id
            """)
    List<ServiceOption> findMenu(Long businessId);
}