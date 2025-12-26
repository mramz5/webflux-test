package org.isoft.webflux.util;

import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.ServerResponse;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public class RouterFunctionUtil {
    public static Mono<ServerResponse> getInternalServerErrorResponse(Throwable throwable, ServerWebExchange exchange) {
        return ServerResponse
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .bodyValue(ReactorUtil.getErrorMap(exchange, throwable));
    }

    public static Mono<ServerResponse> getBadRequestResponse(Throwable throwable, ServerWebExchange exchange) {
        return ServerResponse
                .badRequest()
                .bodyValue(ReactorUtil.getErrorMap(exchange, throwable));
    }
}
