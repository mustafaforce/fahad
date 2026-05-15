package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.BookCommand;
import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.domain.port.repository.BookSearchCriteria;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;

public interface BookCatalogService {
    Book create(BookCommand cmd);
    Book update(Long id, BookCommand cmd);
    Book getById(Long id);
    Page<Book> search(BookSearchCriteria criteria, PageQuery page);
    void delete(Long id);
}
