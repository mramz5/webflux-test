package org.isoft.webflux.service;

import lombok.AllArgsConstructor;
import org.isoft.webflux.entity.IP2Location;
import org.isoft.webflux.respositories.IP2LocationRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@AllArgsConstructor
public class IP2LocationService {
    private final IP2LocationRepository repository;

    public Flux<IP2Location> findByCountryCode(String countryCode) {
        return repository.findByCountryCode(countryCode);
    }
}
