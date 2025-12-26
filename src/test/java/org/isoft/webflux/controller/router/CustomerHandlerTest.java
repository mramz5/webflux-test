package org.isoft.webflux.controller.router;

import org.isoft.webflux.config.Paginator;
import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.service.CustomerService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.reactive.function.server.MockServerRequest;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.test.StepVerifier;

import java.net.URI;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@SpringBootTest
class CustomerHandlerTest {
    @Autowired
    private CustomerService customerService;
    private WebTestClient testClient;

    @BeforeEach
    void setUp() {
        testClient = WebTestClient.bindToServer()
                .baseUrl("http://localhost:8080/customer/")
                .build();
    }

    @Test
    void findById() {
        List<CustomerDTO> customerDTOS = customerService
                .findAll(Paginator.of(0, 10))
                .collectList()
                .block();
        Assertions.assertNotNull(customerDTOS);

        for (int i : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10,11, -1}) {
            testClient.get()
                    .uri("/" + i)
                    .exchange()
                    .expectBody(Object.class)
                    .consumeWith(result -> {
                        if (i > 0 && i < 11) {
                            LinkedHashMap<String,Object> linkedHashMap = (LinkedHashMap) result.getResponseBody();
                            Assertions.assertEquals(customerDTOS.get(i - 1).getId(), linkedHashMap.get("id"));
                            Assertions.assertEquals(customerDTOS.get(i - 1).getName(), linkedHashMap.get("name"));
                            Assertions.assertEquals(customerDTOS.get(i - 1).getEmail(), linkedHashMap.get("email"));
                        }
                        else if (i == -1) {
                            Map<String, String> responseBody = (Map) result.getResponseBody();
                            Assertions.assertNotNull(responseBody);
                            Assertions.assertEquals("400 BAD_REQUEST \"Invalid parameter : -1", responseBody.get("error"));
                        } else
                            Assertions.assertEquals(HttpStatus.NOT_FOUND, (result.getStatus()));
                    });
//                            .exchange(clientResponse -> {
//                                if (i > 0 && i < 10) {
//                                    return clientResponse.bodyToMono(CustomerDTO.class)
//                                            .map(dto -> {
//                                                assertEquals(customerDTOS.get(i - 1), dto);
//                                                return clientResponse;
//                                            });
//                                } else if (i == 10) {
//                                    if (clientResponse.statusCode() != HttpStatus.NOT_FOUND) {
//                                        return Mono.error(new AssertionError("Expected 404, got " + clientResponse.statusCode()));
//                                    }
//                                    return Mono.empty();
//                                } else {
//                                    if (clientResponse.statusCode() != HttpStatus.BAD_REQUEST) {
//                                        return Mono.error(new AssertionError("Expected 400, got " + clientResponse.statusCode()));
//                                    }
//                                    return Mono.empty();
//                                }
//                            })
//                    )
//                    .verifyComplete();
        }
//            else if (i == 10)
//                serverResponseFirstStep.assertNext(serverResponse -> Assertions.assertEquals(HttpStatus.NOT_FOUND, serverResponse.statusCode()))
//                        .verifyComplete();
//            else if (i == -1)
//                serverResponseFirstStep
//                        .assertNext(serverResponse -> Assertions.assertEquals(HttpStatus.BAD_REQUEST, serverResponse.statusCode()))
//                        .verifyComplete();
    }

    @Test
    void findAll() {
        List<CustomerDTO> customerDTOS = customerService
                .findAll(Paginator.of(0, 10))
                .collectList()
                .block();
        StepVerifier.FirstStep<ServerResponse> customerDTOFirstStep = MockServerRequest.builder()
                .uri(URI.create("http://localhost:8080/customer/all"))
                .build()
                .bodyToFlux(ServerResponse.class)
                .as(StepVerifier::create);
    }

    @Test
    void save() {
    }

    @Test
    void update() {
    }

    @Test
    void deleteById() {
    }
}