package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SpringDataBookRepository extends JpaRepository<Book, Long> {

    @EntityGraph(attributePaths = "category")
    @Override
    Optional<Book> findById(Long id);

    @EntityGraph(attributePaths = "category")
    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    @EntityGraph(attributePaths = "category")
    @Query("""
        SELECT b FROM Book b
        WHERE (:q IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(b.author) LIKE LOWER(CONCAT('%', :q, '%'))
               OR b.isbn LIKE CONCAT('%', :q, '%'))
          AND (:categoryId IS NULL OR b.category.id = :categoryId)
          AND (:onlyAvailable = false OR b.availableCopies > 0)
        """)
    Page<Book> search(@Param("q") String q,
                      @Param("categoryId") Long categoryId,
                      @Param("onlyAvailable") boolean onlyAvailable,
                      Pageable pageable);
}
