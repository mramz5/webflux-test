package org.isoft.webflux.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.isoft.webflux.config.Paginator;
import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@AllArgsConstructor
//@RestController
//@RequestMapping(value = "customer", produces = {MediaType.TEXT_EVENT_STREAM_VALUE, MediaType.APPLICATION_JSON_VALUE})
@Validated
@Tag(name = "customer", description = "customer api")
public class CustomerController {
    private final CustomerService customerService;

    @Operation(
            summary = "fetch a customer",
            parameters = {@Parameter(name = "id", required = true)},
            responses = {
                    @ApiResponse(description = "customer not found", responseCode = "404"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @GetMapping(value = "{id}")
    public Mono<ResponseEntity<CustomerDTO>> findById(@Valid @NotNull @PathVariable @Positive Integer id) {
        return customerService
                .findById(id)
                .map(ResponseEntity::ok)
                .onErrorResume(throwable ->  Mono.just(ResponseEntity.badRequest().build()))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "fetch all customers",
            responses = {@ApiResponse(responseCode = "200")}
    )
    @GetMapping("all")
    public ResponseEntity<Flux<CustomerDTO>> findAll(@RequestParam(defaultValue = "0") Integer page,
                                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        Flux<CustomerDTO> flux = customerService.findAll(Paginator.of(page, pageSize))
                .onErrorResume(throwable -> Mono.just(new CustomerDTO(-1, throwable.getMessage(), null)))
                .onErrorContinue((throwable, o) -> {
                    log.error("error : {} occurred for : {} , continuing response... ", throwable.getMessage(), o);
                });
        return ResponseEntity.ok(flux);
    }

    @Operation(
            summary = "insert a customer.",
            description = "if the id is exists or the input customer is invalid it will encounter an error else save the entity",
            responses = {
                    @ApiResponse(responseCode = "404", description = "if the passed customer has and id or a constraint is violated"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @PostMapping("/save")
    public Mono<CustomerDTO> save(@RequestBody @Valid CustomerDTO dto) {
        return customerService.save(dto)
                .onErrorReturn(new CustomerDTO(-1, null, null));
    }

    @Operation(
            summary = "update a customer with given id"
            , description = "if the input customer is invalid it will encounter an error else update the entity",
            responses = {
                    @ApiResponse(responseCode = "404", description = "if the passed customer has and id or a constraint is violated"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @PutMapping("update")
    public Mono<CustomerDTO> update(@RequestBody @Valid CustomerDTO dto) {
        return customerService.update(dto)
                .onErrorReturn(dto);
    }

    @DeleteMapping
    public Mono<ResponseEntity<Boolean>> deleteById(@PathVariable @Valid @Positive @NotNull Integer id) {
        return this.customerService
                .deleteByCustomerId(id)
                .map(result -> result ? ResponseEntity.ok(true) : ResponseEntity.notFound().build());
    }
}
