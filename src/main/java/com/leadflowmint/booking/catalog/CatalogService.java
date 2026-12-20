package com.leadflowmint.booking.catalog;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.leadflowmint.booking.business.Business;
import com.leadflowmint.booking.business.BusinessRepository;
import com.leadflowmint.booking.catalog.MenuResponse.OptionItem;
import com.leadflowmint.booking.catalog.MenuResponse.ServiceItem;
import com.leadflowmint.booking.common.error.NotFoundException;

@Service
public class CatalogService {

    private final BusinessRepository businesses;
    private final ServiceOptionRepository options;

    public CatalogService(BusinessRepository businesses, ServiceOptionRepository options) {
        this.businesses = businesses;
        this.options = options;
    }

    public MenuResponse getMenu(String slug) {
        // 1. Which groomer is this? Unknown slug -> 404.
        Business business = businesses.findBySlugAndActiveTrue(slug)
                .orElseThrow(() -> new NotFoundException("We couldn't find that groomer."));

        // 2. Get that groomer's options and group them under their service.
        Map<Long, ServiceItem> services = new LinkedHashMap<>(); // keeps menu order
        for (ServiceOption option : options.findMenu(business.getId())) {
            GroomingService service = option.getService();
            services.computeIfAbsent(service.getId(), id -> new ServiceItem(
                            id, service.getName(), service.getDescription(), new ArrayList<>()))
                    .options()
                    .add(new OptionItem(option.getId(), option.getName(),
                            option.getPriceCents(), option.getDurationMinutes()));
        }

        return new MenuResponse(business.getName(), List.copyOf(services.values()));
    }
}