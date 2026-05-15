package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.BookDto;
import com.fahad.knowledge.client.domain.model.Page;

import java.util.Map;

public interface BookApi {
    Page<BookDto> search(String q, Long categoryId, boolean onlyAvailable, int page, int size);
    BookDto get(Long id);
    BookDto create(Map<String, Object> payload);
    BookDto update(Long id, Map<String, Object> payload);
    void delete(Long id);
}
