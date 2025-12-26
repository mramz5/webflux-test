package org.isoft.webflux.config.filter;

import lombok.AllArgsConstructor;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.isoft.webflux.service.IP2LocationService;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.math.BigInteger;
import java.net.*;

@Slf4j
@Component
@Order(1)
@AllArgsConstructor
public class TrustedIpFilter implements WebFilter {
    private final IP2LocationService ip2LocationService;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        exchange.getRequest().getAttributes().put("greeting", "hello");

        InetSocketAddress address = exchange.getRequest().getRemoteAddress();
        if (address == null || address.getAddress() == null)
            return chain.filter(exchange);
        BigInteger reqAddress = new BigInteger(toIPv4MappedIPv6(address.getAddress()).getAddress());

        return ip2LocationService.findByCountryCode("IR")
                .flatMap(ip2Location -> {
                    if (reqAddress.compareTo(ip2Location.getIpFrom()) >= 0 && reqAddress.compareTo(ip2Location.getIpTo()) <= 0)
                        return Mono.error(new RuntimeException("not supported country!"));
                    return Mono.empty();
                })
                .then(chain.filter(exchange));
    }

    public static Inet6Address toIPv4MappedIPv6(@NonNull InetAddress ip) {
        if (ip instanceof Inet6Address)
            return (Inet6Address) ip;
        byte[] v4 = ip.getAddress();
        byte[] v6 = new byte[16];

        v6[10] = (byte) 0xFF;
        v6[11] = (byte) 0xFF;

        System.arraycopy(v4, 0, v6, 12, 4);
        try {
            return Inet6Address.getByAddress(null, v6, -1);
        } catch (UnknownHostException e) {
            throw new IllegalArgumentException("Invalid IPv4 address bytes", e);
        }
    }
}