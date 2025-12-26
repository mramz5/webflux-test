package org.isoft.webflux.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.isoft.webflux.config.Constants;
import org.springframework.data.annotation.Id;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class CustomerOrderDTO{
    private UUID orderId;
    @NotNull(message = Constants.INVALID_PARAM_MESSAGE+Constants.CUSTOMER)
    private Integer customerId;
    @NotNull(message = Constants.INVALID_PARAM_MESSAGE+Constants.PRODUCT)
    private Integer productId;

    @Positive(message = Constants.INVALID_PARAM_MESSAGE+"amount")
    private Integer amount;
    private Instant orderDate;
}