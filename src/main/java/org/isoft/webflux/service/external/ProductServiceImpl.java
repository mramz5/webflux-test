package org.isoft.webflux.service.external;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.isoft.webflux.entity.Product;
import org.isoft.webflux.config.ProductServiceProperties;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.security.SecureRandom;
import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private static RestClient restClient;
    private ProductServiceProperties productServiceProperties;

    @PostConstruct
    @Override
    public void setClient() {
        if (restClient == null)
            restClient = RestClient
                    .builder()
                    .baseUrl(productServiceProperties.getAddress())
                    .defaultHeader("X_SOME", new SecureRandom().nextDouble() * 1000 + 1 + "")
                    .build();
    }

        @Override
        public Mono<List<Product>> doGet() {
            return Mono.fromCallable(() -> restClient
                            .get()
                        .uri(productServiceProperties.getUris().getFirst())
                        .retrieve()
                        .body(new ParameterizedTypeReference<List<Product>>() {
                        })).subscribeOn(Schedulers.boundedElastic())
                .doOnNext(o -> System.out.println("received: " + o));
    }
}
