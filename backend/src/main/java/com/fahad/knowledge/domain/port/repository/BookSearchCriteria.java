package com.fahad.knowledge.domain.port.repository;

public record BookSearchCriteria(String query, Long categoryId, boolean onlyAvailable) {
    public static BookSearchCriteria all() {
        return new BookSearchCriteria(null, null, false);
    }
}
