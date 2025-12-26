package org.isoft.webflux.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigInteger;

@Getter
@Setter
@AllArgsConstructor
@Table("ip2location")
public class IP2Location {
    public record IPKey(BigInteger ipFrom, BigInteger ipTo) {}

    @Id
    private IPKey id;
    private BigInteger ipFrom;
    private BigInteger ipTo;
    private String countryCode;
    private String countryName;

}
