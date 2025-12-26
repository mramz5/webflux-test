package org.isoft.webflux.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailsDto {
    public static final String GET_ORDER_DETAILS_BY_PRODUCT_DESC_QUERY = """
             select co.order_id,
                                                      c.name as customer_name,
                                                      co.amount,
                                                      co.order_date
                                               from accounts.customer c
                                                        left join accounts.customer_order co on c.id = co.customer_id
                                                        left join accounts.product p on co.product_id = p.id
                                               where p.description = :productDesc
                                               order by co.amount desc
            """;

    private String orderId;
    private String customerName;
    private Integer amount;
    private Instant orderDate;
}
