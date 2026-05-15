package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.web.dto.BookResponse;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookResponse toResponse(Book b) {
        return new BookResponse(
                b.getId(), b.getIsbn(), b.getTitle(), b.getAuthor(),
                b.getPublisher(), b.getPublishYear(),
                b.getCategory() == null ? null : b.getCategory().getId(),
                b.getCategory() == null ? null : b.getCategory().getName(),
                b.getTotalCopies(), b.getAvailableCopies(),
                b.getCoverUrl(), b.getDescription());
    }
}
