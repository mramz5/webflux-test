package org.isoft.webflux.respositories;

import org.isoft.webflux.entity.IP2Location;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Configuration
@Repository
public interface IP2LocationRepository extends ReactiveCrudRepository<IP2Location, IP2Location.IPKey> {
    @Query("SELECT * FROM accounts.ip2location WHERE country_code = :countryCode")
    Flux<IP2Location> findByCountryCode(@Param("countryCode") String countryCode);
}