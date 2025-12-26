package org.isoft.webflux.exception.handler;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.server.ServerWebExchange;

import java.net.URI;

@RestControllerAdvice
@Order(-1)
@ConditionalOnMissingBean(RouterFunction.class)
public class GlobalControllerExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleBusinessError(Exception ex, ServerWebExchange exchange) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problemDetail.setTitle("internal server error");
        problemDetail.setType(URI.create("https://datatracker.ietf.org/doc/html/rfc7231#section-6.6.1"));
        problemDetail.setDetail(ex.getMessage() == null ?
                "some error occurred in the server,maybe from the request format or the server itself" :
                ex.getMessage());
        problemDetail.setInstance(URI.create(exchange.getRequest().getURI().toString()));

        return problemDetail;
    }
}