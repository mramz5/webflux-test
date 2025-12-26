package org.isoft.webflux.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.isoft.webflux.dto.CustomerOrderDTO;
import org.isoft.webflux.dto.OrderDetailsDto;
import org.isoft.webflux.entity.Product;
import org.isoft.webflux.service.CustomerOrderService;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping(value = "customer-order", produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
@Validated
@Tag(name = "customer order", description = "customer order api")
public class CustomerOrderController {
    private final CustomerOrderService customerOrderService;

    @Operation(
            summary = "fetch a customer",
            parameters = {@Parameter(name = "id", required = true)},
            responses = {
                    @ApiResponse(description = "customer order not found", responseCode = "404"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @GetMapping("{id}")
    public Mono<CustomerOrderDTO> findById(@PathVariable UUID id) {
        return customerOrderService.findById(id);
    }

    @Operation(
            summary = "fetch all customers",
            responses = {@ApiResponse(responseCode = "200")}
    )
    @GetMapping("all")
    public Flux<CustomerOrderDTO> findAll() {
        return customerOrderService.findAll();
    }

    @Operation(
            summary = "fetch products for given customer ordered by the customer name",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404", description = "if the passed name is blank")}
    )
    @GetMapping("find-product-by-customerName")
    public Flux<Product> findProductByCustomerName(@Valid @NotBlank String customerName) {
        return customerOrderService.findProductByCustomerName(customerName);
    }

    @Operation(
            summary = "get order details by product description",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404", description = "if the passed name is blank")}
    )
    @GetMapping("get-order-details-by-productDesc/{productDesc}")
    public Flux<OrderDetailsDto> getOrderDetailsByProductDesc(@Valid @NotBlank @PathVariable String productDesc) {
        return customerOrderService.getOrderDetailsByProductDesc(productDesc);
    }

    @Operation(
            summary = "insert a customer",
            description = "if the id is exists or the input customer is invalid it will encounter an error else save the entity",
            responses = {
                    @ApiResponse(responseCode = "404", description = "if the passed customer has and id or a constraint is violated"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @PostMapping("/save")
    public Mono<CustomerOrderDTO> save(@RequestBody @Valid CustomerOrderDTO dto) {
        return customerOrderService.save(dto);
    }

    @Operation(
            summary = "update a customer with given id",
            description = "if the input customer is invalid it will encounter an error else update the entity",
            responses = {
                    @ApiResponse(responseCode = "404", description = "if the passed customer has and id or a constraint is violated"),
                    @ApiResponse(responseCode = "200")
            }
    )
    @PutMapping("update")
    public Mono<CustomerOrderDTO> update(@RequestBody @Valid CustomerOrderDTO dto) {
        return customerOrderService.update(dto);
    }
}