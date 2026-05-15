package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.domain.port.repository.Page;

import java.util.List;
import java.util.function.Function;

public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages) {
    public static <D, R> PageResponse<R> from(Page<D> page, Function<D, R> mapper) {
        return new PageResponse<>(
                page.content().stream().map(mapper).toList(),
                page.page(), page.size(), page.totalElements(), page.totalPages());
    }
}
