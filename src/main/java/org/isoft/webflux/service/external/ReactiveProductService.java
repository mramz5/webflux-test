package org.isoft.webflux.service.external;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.isoft.webflux.config.Constants;
import org.isoft.webflux.config.ProductServiceProperties;
import org.isoft.webflux.entity.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
@AllArgsConstructor
public class ReactiveProductService implements ProductService {
    private final Logger logger= LoggerFactory.getLogger(ReactiveProductService.class);
    private static WebClient webClient;
    private final ProductServiceProperties productServiceProperties;

    @PostConstruct
    @Override
    public void setClient() {
        webClient=WebClient.builder()
                .baseUrl(productServiceProperties.getAddress())
                .build();

    }

    @Override
    public Flux<Product> doGet() {
        String getUri = productServiceProperties.getUris().get(Constants.DEMO01_PRODUCTS_NOTORIOUS_URI);
        return webClient
                .get()
                .uri(getUri)
                .retrieve()
                .bodyToFlux(Product.class)
                .doOnNext(e-> logger.info("received  : {}", e))
                .doOnComplete(()->logger.info("stream from {} completed!",getUri))
                .doOnCancel(() -> logger.info("{} cancelled!",getUri))
                .doOnError(e->logger.error("Error {} occurred in : {} ",getUri,e.getMessage()));
    }
}
