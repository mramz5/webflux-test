package org.isoft.webflux.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@AllArgsConstructor
@Getter
@Setter
public class ProductDTO implements BaseDTO {
    @Id
    private Integer id;
    @NotBlank
    private String description;
    @Positive(message = "invalid price")
    private long price;
}