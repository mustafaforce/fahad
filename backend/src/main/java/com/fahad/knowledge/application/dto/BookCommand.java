package com.fahad.knowledge.application.dto;

public record BookCommand(
        String isbn,
        String title,
        String author,
        String publisher,
        Integer publishYear,
        Long categoryId,
        Integer totalCopies,
        String coverUrl,
        String description
) {}
