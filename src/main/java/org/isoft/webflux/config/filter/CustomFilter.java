package org.isoft.webflux.config.filter;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Order(2)
@Component
public class CustomFilter implements WebFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        String greeting = exchange.getAttributeOrDefault("greeting", "Hello");
        exchange.getResponse().getHeaders().add("x-hello", greeting);
        return chain.filter(exchange);
    }
}
