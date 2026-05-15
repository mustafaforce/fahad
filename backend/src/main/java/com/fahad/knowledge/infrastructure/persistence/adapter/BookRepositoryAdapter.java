package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.domain.port.repository.BookRepository;
import com.fahad.knowledge.domain.port.repository.BookSearchCriteria;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BookRepositoryAdapter implements BookRepository {

    private final SpringDataBookRepository jpa;

    @Override public Book save(Book book) { return jpa.save(book); }
    @Override public Optional<Book> findById(Long id) { return jpa.findById(id); }
    @Override public Optional<Book> findByIsbn(String isbn) { return jpa.findByIsbn(isbn); }
    @Override public boolean existsByIsbn(String isbn) { return jpa.existsByIsbn(isbn); }

    @Override
    public Page<Book> search(BookSearchCriteria c, PageQuery page) {
        var p = jpa.search(c.query(), c.categoryId(), c.onlyAvailable(), PageMapper.toPageable(page));
        return PageMapper.toDomain(p);
    }

    @Override public long count() { return jpa.count(); }
    @Override public void deleteById(Long id) { jpa.deleteById(id); }
}
