package org.isoft.webflux.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Getter
@Setter
@AllArgsConstructor
public class Customer{
    @Id
    private Integer id;
    private String name;
    private String email;
}