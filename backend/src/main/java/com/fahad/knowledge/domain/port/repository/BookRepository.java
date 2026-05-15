package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Book;

import java.util.Optional;

public interface BookRepository {
    Book save(Book book);
    Optional<Book> findById(Long id);
    Optional<Book> findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    Page<Book> search(BookSearchCriteria criteria, PageQuery page);
    long count();
    void deleteById(Long id);
}
