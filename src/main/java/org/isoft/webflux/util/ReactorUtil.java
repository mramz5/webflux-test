package org.isoft.webflux.util;

import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ServerWebExchange;

import java.util.HashMap;
import java.util.Map;

public class ReactorUtil {
    public static Map<String, String> getErrorMap(ServerWebExchange exchange, Throwable e) {
        Map<String, String> map = new HashMap<>();
        map.put("error", e.getMessage());
        map.put("path", exchange.getRequest().getURI().getPath());
        HttpStatusCode statusCode = exchange.getResponse().getStatusCode();
        if (statusCode != null)
            map.put("status", String.valueOf(statusCode.value()));
        map.put("requestId",exchange.getRequest().getId());
        return map;
    }
}
