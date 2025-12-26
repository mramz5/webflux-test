package org.isoft.webflux.controller.router;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
@AllArgsConstructor
public class RoutingConfig {
    private final CustomerHandler customerHandler;

    @Bean
    public RouterFunction<ServerResponse> config() {
        return RouterFunctions.route()
                .GET("/customer/all", customerHandler::findAll)
                .GET("/customer/{id}", customerHandler::findById)
                .POST("/customer/save", customerHandler::save)
                .PUT("/customer/update", customerHandler::update)
                .DELETE("/customer/delete/{id}", customerHandler::deleteById)
                .build();
    }
}