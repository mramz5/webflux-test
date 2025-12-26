package org.isoft.webflux.service;

import lombok.AllArgsConstructor;
import org.isoft.webflux.dto.CustomerOrderDTO;
import org.isoft.webflux.dto.OrderDetailsDto;
import org.isoft.webflux.entity.Product;
import org.isoft.webflux.mapper.CustomerOrderMapper;
import org.isoft.webflux.respositories.CustomerOrderRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CustomerOrderService {
    private final CustomerOrderRepository repository;

    public Mono<CustomerOrderDTO> findById(UUID uuid) {
        return repository
                .findById(uuid)
                .map(CustomerOrderMapper.INSTANCE::toDTO);
    }

    public Flux<CustomerOrderDTO> findAll() {
        return repository
                .findAllBy(PageRequest.of(0, 3).withSort(Sort.by(Sort.Direction.DESC, "orderId")))
                .delayElements(Duration.ofMillis(500))
                .map(CustomerOrderMapper.INSTANCE::toDTO);
    }

    public Flux<Product> findProductByCustomerName(String customerName) {
        return repository.findProductByCustomerName(PageRequest.of(0, 2), customerName);
    }

    public Flux<OrderDetailsDto> getOrderDetailsByProductDesc(String productDesc) {
        return repository.getOrderDetailsByProductDesc(productDesc);
    }

    public Mono<CustomerOrderDTO> save(CustomerOrderDTO dto) {
        return dto.getOrderId() != null ? Mono.error(new UnsupportedOperationException("insert instead of update")) :
                repository.save(CustomerOrderMapper.INSTANCE.toEntity(dto))
                        .map(CustomerOrderMapper.INSTANCE::toDTO);
    }

    public Mono<CustomerOrderDTO> update(CustomerOrderDTO dto) {
        return Mono
                .from(findById(dto.getOrderId()))
                .then(this.save(dto));
    }
}
