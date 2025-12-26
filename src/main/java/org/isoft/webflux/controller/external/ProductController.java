package org.isoft.webflux.controller.external;

import lombok.AllArgsConstructor;
import org.isoft.webflux.entity.Product;
import org.isoft.webflux.service.external.ProductServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("product")
public class ProductController {
    private ProductServiceImpl productService;

    @GetMapping(value = "doGet")
    public ResponseEntity<Mono<List<Product>>> doGet() {
        return ResponseEntity.ok(productService.doGet());
    }
}