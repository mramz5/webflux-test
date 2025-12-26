package org.isoft.webflux.controller.router;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.AllArgsConstructor;
import org.isoft.webflux.config.Paginator;
import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.exception.BindingException;
import org.isoft.webflux.exception.InvalidParamException;
import org.isoft.webflux.service.CustomerService;
import org.isoft.webflux.validator.CustomerValidator;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Set;

@AllArgsConstructor
@Component
public class CustomerHandler {
    private final CustomerService customerService;
    private final Validator validator;
    private final CustomerValidator customerValidator;

    public Mono<ServerResponse> findById(ServerRequest request) {
        int id = Integer.parseInt(request.pathVariable("id"));
        if (id <= 0)
            throw new InvalidParamException(id);
        return customerService
                .findById(id)
                .defaultIfEmpty(CustomerDTO.getInvalidCustomerDto())
                .flatMap(dto ->
                        dto.equals(CustomerDTO.getInvalidCustomerDto()) ?
                                ServerResponse.notFound().build() :
                                ServerResponse.ok().bodyValue(dto))
                /*.onErrorResume(throwable -> RouterFunctionUtil.getBadRequestResponse(throwable, request.exchange()))*/;
    }


    public Mono<ServerResponse> findAll(ServerRequest request) {
        int page = Integer.parseInt(request.queryParam("page").orElse("0"));
        int pageSize = Integer.parseInt(request.queryParam("pageSize").orElse("10"));
        return customerService.findAll(Paginator.of(page, pageSize))
                .then(ServerResponse.ok().build())
                /*.onErrorResume(throwable -> RouterFunctionUtil.getInternalServerErrorResponse(throwable, request.exchange()))*/;
    }


    public Mono<ServerResponse> save(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(CustomerDTO.class)
                .flatMap(dto -> {
                    BindingException be = customerValidator.validateForCreate(dto);
                    return this.validateCustomer(dto).onerre.then(be.hasError() ? Mono.error(be) : Mono.empty());
                })
                .then(ServerResponse.ok().bodyValue(CustomerDTO.class))
              /*  .onErrorResume(throwable -> {
                    if (throwable.getClass().equals(UnsupportedOperationException.class) || throwable.getClass().equals(BindingException.class))
                        return RouterFunctionUtil.getBadRequestResponse(throwable, serverRequest.exchange());
                    return RouterFunctionUtil.getInternalServerErrorResponse(throwable, serverRequest.exchange());
                })*/;
    }


    public Mono<ServerResponse> update(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(CustomerDTO.class)
                .flatMap(dto -> {
                    BindingException be = customerValidator.validateForUpdate(dto);
                    return this.validateCustomer(dto).then(be.hasError() ? Mono.error(be) : Mono.empty());
                })
                .then(ServerResponse.ok().bodyValue(CustomerDTO.class))
                /*.onErrorResume(throwable -> throwable.getClass().equals(BindingException.class) ? RouterFunctionUtil.getBadRequestResponse(throwable, serverRequest.exchange()) :
                        RouterFunctionUtil.getInternalServerErrorResponse(throwable, serverRequest.exchange()))*/;
    }

    public Mono<ServerResponse> deleteById(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(Integer.class)
                .flatMap(id -> customerService.deleteByCustomerId(id).then(ServerResponse.ok().build()))
                /*.onErrorResume(throwable -> RouterFunctionUtil.getInternalServerErrorResponse(throwable, serverRequest.exchange()))*/;
    }

    private Mono<?> validateCustomer(CustomerDTO dto) {
        Set<ConstraintViolation<CustomerDTO>> results = validator.validate(dto);
        BindingException bindingException = new BindingException(CustomerDTO.class);
        if (!results.isEmpty())
            for (ConstraintViolation<CustomerDTO> constraintViolation : results)
                bindingException.addError(constraintViolation.getMessage());
        if (bindingException.hasError())
            return Mono.error(bindingException);
        return Mono.empty();
    }
}
