package org.isoft.webflux.respositories;

import org.isoft.webflux.dto.OrderDetailsDto;
import org.isoft.webflux.entity.CustomerOrder;
import org.isoft.webflux.entity.Product;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.UUID;

public interface CustomerOrderRepository extends ReactiveCrudRepository<CustomerOrder, UUID> {
    Flux<CustomerOrder> findAllBy(PageRequest pageRequest);

    @Query("""
            select p.*
            from accounts.customer c
                     left join accounts.customer_order co on c.id = co.customer_id
                     left join accounts.product p on co.product_id = p.id
            where c.name= :customerName
            order by c.name;""")
    Flux<Product> findProductByCustomerName(PageRequest pageRequest, String customerName);

    @Query("""
            
            select co.order_id,
                                                      c.name as customer_name,
                                                      co.amount,
                                                      co.order_date
                                               from accounts.customer c
                                                        left join accounts.customer_order co on c.id = co.customer_id
                                                        left join accounts.product p on co.product_id = p.id
                                               where p.description = :productDesc
                                               order by co.amount desc
            """)
    Flux<OrderDetailsDto> getOrderDetailsByProductDesc(String productDesc);
}
