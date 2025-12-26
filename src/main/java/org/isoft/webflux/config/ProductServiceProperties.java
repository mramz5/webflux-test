package org.isoft.webflux.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Getter
@Configuration
@ConfigurationProperties("product-service")
public class ProductServiceProperties {
    @Setter
    private String protocol;
    @Setter
    private String host;
    @Setter
    private int port;
    private final List<String> uris = new ArrayList<>();
    /**
     * protocol://host:port
     */
    @Setter
    private String address;
}
