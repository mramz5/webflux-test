package org.isoft.webflux.respositories;

import org.isoft.webflux.entity.Customer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerRepository extends ReactiveCrudRepository<Customer, Integer> {
    Flux<Customer> findByEmailStartingWith(String emailEnding);
    Flux<Customer> findBy(Pageable pageable);

    @Modifying
    @Query("delete from accounts.customer where id = :id")
    Mono<Integer> deleteByCustomerId(Integer id);
}