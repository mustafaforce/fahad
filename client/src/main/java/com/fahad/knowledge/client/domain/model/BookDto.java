package com.fahad.knowledge.client.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookDto(
        Long id, String isbn, String title, String author, String publisher,
        Integer publishYear, Long categoryId, String categoryName,
        Integer totalCopies, Integer availableCopies,
        String coverUrl, String description
) {}
