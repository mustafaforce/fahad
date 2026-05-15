package com.fahad.knowledge.web.dto;

public record BookResponse(
        Long id,
        String isbn,
        String title,
        String author,
        String publisher,
        Integer publishYear,
        Long categoryId,
        String categoryName,
        Integer totalCopies,
        Integer availableCopies,
        String coverUrl,
        String description
) {}
