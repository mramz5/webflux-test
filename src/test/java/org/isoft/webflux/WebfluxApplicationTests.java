package org.isoft.webflux;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.ArrayList;

@SpringBootTest
class WebfluxApplicationTests {

    @Test
    void contextLoads() {

    }

    @Test
    void getItems() {
        final String[] errorMessage = {""};
        // Simulate emitting 100 items and an error on the 101st item
        StepVerifier.FirstStep<ResponseEntity<String>> firstStep = Flux.range(1, 101)
                .map(i -> {
                    if (i == 101) {
                        // Simulate an error when processing the 101st item
                        throw new RuntimeException("Error processing item 101");
                    }
                    return ResponseEntity.ok("Item " + i);
                })
                .onErrorResume(e -> {
                    // Handle the error and return a 500 status code for the error
                    return Flux.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body(errorMessage[0] = "Error: " + e.getMessage()));
                }).as(StepVerifier::create);

        int i = 1;
        while (i != 101) {
            firstStep.expectNext();
            i++;
        }
        firstStep.expectNext(ResponseEntity.internalServerError().body(errorMessage[0]));

    }

    @Test
    void some() {
        Flux.range(1, 20)
                .map(i -> {
                    if (true) throw new RuntimeException("Error in range " + i);
                    return -1;
                }).as(StepVerifier::create)
                .expectError()
                .verify();
    }
}
