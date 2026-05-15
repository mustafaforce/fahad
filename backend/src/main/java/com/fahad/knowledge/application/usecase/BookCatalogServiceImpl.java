package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.BookCommand;
import com.fahad.knowledge.domain.exception.BusinessRuleException;
import com.fahad.knowledge.domain.exception.DuplicateResourceException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.domain.model.Category;
import com.fahad.knowledge.domain.port.repository.BookRepository;
import com.fahad.knowledge.domain.port.repository.BookSearchCriteria;
import com.fahad.knowledge.domain.port.repository.CategoryRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.BookCatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookCatalogServiceImpl implements BookCatalogService {

    private final BookRepository bookRepo;
    private final CategoryRepository categoryRepo;

    @Override
    @Transactional
    public Book create(BookCommand cmd) {
        if (bookRepo.existsByIsbn(cmd.isbn())) {
            throw new DuplicateResourceException("ISBN already exists: " + cmd.isbn());
        }
        int total = cmd.totalCopies() == null ? 1 : cmd.totalCopies();
        if (total < 1) throw new BusinessRuleException("totalCopies must be >= 1");

        Book book = Book.builder()
                .isbn(cmd.isbn())
                .title(cmd.title())
                .author(cmd.author())
                .publisher(cmd.publisher())
                .publishYear(cmd.publishYear())
                .category(resolveCategory(cmd.categoryId()))
                .totalCopies(total)
                .availableCopies(total)
                .coverUrl(cmd.coverUrl())
                .description(cmd.description())
                .build();
        return bookRepo.save(book);
    }

    @Override
    @Transactional
    public Book update(Long id, BookCommand cmd) {
        Book b = getById(id);
        if (!b.getIsbn().equals(cmd.isbn()) && bookRepo.existsByIsbn(cmd.isbn())) {
            throw new DuplicateResourceException("ISBN already exists: " + cmd.isbn());
        }
        int newTotal = cmd.totalCopies() == null ? b.getTotalCopies() : cmd.totalCopies();
        int onLoan = b.getTotalCopies() - b.getAvailableCopies();
        if (newTotal < onLoan) {
            throw new BusinessRuleException("Cannot reduce totalCopies below currently-loaned count (" + onLoan + ")");
        }
        b.setIsbn(cmd.isbn());
        b.setTitle(cmd.title());
        b.setAuthor(cmd.author());
        b.setPublisher(cmd.publisher());
        b.setPublishYear(cmd.publishYear());
        b.setCategory(resolveCategory(cmd.categoryId()));
        b.setAvailableCopies(b.getAvailableCopies() + (newTotal - b.getTotalCopies()));
        b.setTotalCopies(newTotal);
        b.setCoverUrl(cmd.coverUrl());
        b.setDescription(cmd.description());
        return bookRepo.save(b);
    }

    @Override
    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Book> search(BookSearchCriteria criteria, PageQuery page) {
        return bookRepo.search(criteria, page);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book b = getById(id);
        if (b.getTotalCopies() != b.getAvailableCopies()) {
            throw new BusinessRuleException("Cannot delete a book with active loans");
        }
        bookRepo.deleteById(id);
    }

    private Category resolveCategory(Long categoryId) {
        if (categoryId == null) return null;
        return categoryRepo.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", categoryId));
    }
}
