package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.application.dto.BookCommand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank @Size(max = 20) String isbn,
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 255) String author,
        @Size(max = 128) String publisher,
        Integer publishYear,
        Long categoryId,
        @Min(1) Integer totalCopies,
        @Size(max = 512) String coverUrl,
        String description
) {
    public BookCommand toCommand() {
        return new BookCommand(isbn, title, author, publisher, publishYear,
                categoryId, totalCopies, coverUrl, description);
    }
}
