package org.isoft.webflux.controller.external;

import lombok.AllArgsConstructor;
import org.isoft.webflux.entity.Product;
import org.isoft.webflux.service.external.ReactiveProductService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@AllArgsConstructor
@RestController
@RequestMapping("reactiveProduct")
public class ReactiveProductController {
    private ReactiveProductService productService;

    @GetMapping(value = "doGet", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Product> doGet() {
        return productService.doGet();
    }
}