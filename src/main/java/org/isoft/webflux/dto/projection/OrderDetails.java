package org.isoft.webflux.dto.projection;

import java.time.Instant;

public interface OrderDetails {
    String getOrderId();
    String getCustomerName();
    Integer getAmount();
    Instant getOrderDate();
}
