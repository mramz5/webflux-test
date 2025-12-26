package org.isoft.webflux.config;

import lombok.Getter;

import java.security.InvalidParameterException;

@Getter
public class Paginator {
    private final int page;
    private final int pageSize;

    private Paginator(int page, int pageSize) {
        if (page < 0)
            throw new InvalidParameterException("page");
        if (pageSize < 1)
            throw new InvalidParameterException("pageSize");
        this.page = page;
        this.pageSize = pageSize;
    }

    public static Paginator of(int page, int pageSize) {
        return new Paginator(page, pageSize);
    }
}
