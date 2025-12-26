package org.isoft.webflux.service;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.hibernate.validator.internal.constraintvalidators.AbstractEmailValidator;
import org.isoft.webflux.config.Paginator;
import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.entity.Customer;
import org.isoft.webflux.exception.EntityNotFoundException;
import org.isoft.webflux.exception.InvalidParamException;
import org.isoft.webflux.mapper.CustomerMapper;
import org.isoft.webflux.respositories.CustomerRepository;
import org.isoft.webflux.validator.CustomerValidator;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

import static org.isoft.webflux.config.Constants.CUSTOMER;

@Service
@AllArgsConstructor
public class CustomerService {
    private final CustomerRepository repository;
    private final CustomerValidator customerValidator;

    public Mono<CustomerDTO> findById(Integer id) {
        return id == null || id <= 0 ? Mono.error(new InvalidParamException(id)) :
                repository.findById(id)
                        .flatMap(entity -> Mono.just(CustomerMapper.INSTANCE.toDTO(entity)));
    }

    public Flux<CustomerDTO> findAll(@NonNull Paginator paginator) {
        return repository
                .findBy(PageRequest.of(paginator.getPage(), paginator.getPageSize())
                        .withSort(Sort.by(Sort.Direction.ASC, "id")))
                .delayElements(Duration.ofMillis(500))
                .map(CustomerMapper.INSTANCE::toDTO);
    }

    public Mono<CustomerDTO> save(CustomerDTO dto) {
        return Mono.just(customerValidator.validateForCreate(dto))
                .flatMap(b -> b.hasError() ? Mono.error(b) :
                        repository
                                .save(CustomerMapper.INSTANCE.toEntity(dto))
                                .map(CustomerMapper.INSTANCE::toDTO));
    }

    public Mono<CustomerDTO> update(CustomerDTO dto) {
        return Mono.just(customerValidator.validateForUpdate(dto))
                .flatMap(b -> b.hasError() ? Mono.error(b) : findById(dto.getId())
                        .then(this.save(dto)));

    }

    public Flux<Customer> findByEmailStartingWith(String emailEnding) {
        boolean isValid = emailEnding != null &&
                !emailEnding.isBlank() &&
                new AbstractEmailValidator<Email>().isValid(emailEnding, null);
        return isValid ? Flux.error(new InvalidParamException(emailEnding)) : repository.findByEmailStartingWith(emailEnding);
    }

    public Mono<Boolean> deleteByCustomerId(Integer id) {
        boolean isValid = id != null && id >= 0;
        return isValid ? Mono.error(new InvalidParamException(id)) :
                repository.deleteByCustomerId(id).flatMap(affectedRows -> affectedRows == 0 ? Mono.error(new EntityNotFoundException(CUSTOMER, id)) : Mono.just(true));
    }

    public Mono<Long> count() {
        return repository.count();
    }
}
