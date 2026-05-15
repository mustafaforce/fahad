package com.fahad.knowledge.domain.port.repository;

public record PageQuery(int page, int size, String sortBy, boolean asc) {
    public PageQuery {
        if (page < 0) page = 0;
        if (size <= 0) size = 20;
        if (size > 200) size = 200;
    }
    public static PageQuery of(int page, int size) {
        return new PageQuery(page, size, "id", true);
    }
}
