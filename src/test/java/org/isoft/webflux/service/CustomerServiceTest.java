package org.isoft.webflux.service;

import org.isoft.webflux.config.Paginator;
import org.isoft.webflux.dto.CustomerDTO;
import org.isoft.webflux.dto.OrderDetailsDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.test.StepVerifier;

import java.time.Instant;
import java.util.Locale;
import java.util.Random;

@SpringBootTest
class CustomerServiceTest {
    @Autowired
    private CustomerService customerService;
    @Autowired
    private DatabaseClient databaseClient;
    private final Logger log = LoggerFactory.getLogger(CustomerServiceTest.class);

    @Test
    void findById() {
        StepVerifier.create(customerService.findById(1))
                .expectNext(new CustomerDTO(1, "sam", "sam@yahoo.com"))
                .expectComplete()
                .verify();
    }

    @Test
    void findAll() {
        StepVerifier.create(customerService.findAll(Paginator.of(0, 10)))
                .expectNextCount(10)
                .expectComplete()
                .verify();
    }

    @Test
    void findByEmailStartingWith() {
        String startingEmail = "nooh";
        StepVerifier.create(customerService.findByEmailStartingWith(startingEmail)
                        .doOnNext(c -> {
                            assert c.getEmail().startsWith(startingEmail);
                        }))
                .expectNextCount(2)
                .verifyComplete();
    }

    @Test
    void save() {
        int lastId = customerService.count().block().intValue() + 1;
        CustomerDTO customerDTO = new CustomerDTO(lastId, "ali", "ali@asc.coc");
        //normal save
        StepVerifier
                .create(customerService.save(new CustomerDTO("ali", "ali@asc.coc"))
                        .doOnNext(c -> {
                            assert c.equals(customerDTO);
                        })
                        .then(customerService.count()))
                .expectNext((long) lastId)
                .verifyComplete();

        //invalid fields
        customerDTO.setEmail("aaa");
        customerDTO.setName(null);

        StepVerifier.create(customerService.save(customerDTO)
                        .log())
                .expectError()
                .verify();
    }

    @Test
    void update() {
        Long totalCount = customerService.count().block();
        int lastId = (int) (new Random().nextDouble() * totalCount.intValue() + 1);
        CustomerDTO customer = new CustomerDTO(lastId, "news", "new@yahoo.com");
        StepVerifier
                .create(customerService.findById(lastId)
                        .doOnNext(_customer -> {
                            _customer.setEmail("new@yahoo.com");
                            _customer.setName("news");
                            assert _customer.equals(customer);
                        }).then(customerService.count()))
                .expectNext(totalCount)
                .verifyComplete();
    }

    @Test
    void getOrderDetailsByProductDesc() {
        databaseClient
                .sql(OrderDetailsDto.GET_ORDER_DETAILS_BY_PRODUCT_DESC_QUERY)
                .bind("productDesc", "xiaomi")
                .map((row, rowMetadata) -> {
                    OrderDetailsDto dto = new OrderDetailsDto();
                    String customerName = row.get("customer_name", String.class);
                    Integer amount = row.get("amount", Integer.class);
                    Instant orderDate = row.get("order_date", Instant.class);
                    dto.setCustomerName(customerName != null ? customerName.toUpperCase(Locale.FRENCH) : "default");
                    dto.setAmount(amount != null ? amount * 3 : -1);
                    //order data will not be null as we have a default value for it in db
                    dto.setOrderDate(orderDate.minusSeconds(3600));
                    return dto;
                })
//                .mapProperties(OrderDetailsDto.class) // transform results to this class
                .all()
                .doOnNext(od -> log.info("printed {}", od))
                .as(StepVerifier::create)
                .assertNext(od -> Assertions.assertEquals(1032, od.getAmount()))
                .assertNext(od -> Assertions.assertEquals(369, od.getAmount()))
                .assertNext(od -> Assertions.assertEquals(300, od.getAmount()))
                .verifyComplete();
    }
}