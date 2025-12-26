package org.isoft.webflux.exception.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.isoft.webflux.util.ReactorUtil;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

@Component
@Order(-2)
@AllArgsConstructor
@ConditionalOnBean(RouterFunction.class)
public class GlobalFunctionExceptionHandler implements ErrorWebExceptionHandler {
    private final ObjectMapper objectMapper;

    @SneakyThrows
    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ServerHttpResponse response = exchange.getResponse();

        List<Annotation> annotationList = Arrays.stream(ex.getClass().getAnnotations())
                .filter(annotation -> annotation.annotationType().equals(ResponseStatus.class))
                .toList();

        if (!annotationList.isEmpty())
            response.setStatusCode(((ResponseStatus) annotationList.getFirst()).value());
        else if (ex instanceof UnsupportedOperationException)
            response.setStatusCode(HttpStatus.BAD_REQUEST);
        else
            response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        return exchange.getResponse()
                .writeWith(Mono.just(exchange
                        .getResponse()
                        .bufferFactory()
                        .wrap(objectMapper.writeValueAsBytes(ReactorUtil.getErrorMap(exchange, ex)))));
    }
}
