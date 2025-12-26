package org.isoft.webflux.entity;

import lombok.*;
import org.springframework.data.annotation.Id;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product{
    @Id
    private Integer id;
    private String description;
    private long price;
}