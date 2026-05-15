package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SpringDataLoanRepository extends JpaRepository<Loan, Long> {

    @EntityGraph(attributePaths = {"book", "member"})
    @Override
    Optional<Loan> findById(Long id);

    @EntityGraph(attributePaths = {"book", "member"})
    List<Loan> findByMemberIdAndStatus(Long memberId, Loan.Status status);

    long countByMemberIdAndStatus(Long memberId, Loan.Status status);

    @EntityGraph(attributePaths = {"book", "member"})
    Page<Loan> findByStatus(Loan.Status status, Pageable pageable);

    @EntityGraph(attributePaths = {"book", "member"})
    Page<Loan> findByMemberId(Long memberId, Pageable pageable);

    @EntityGraph(attributePaths = {"book", "member"})
    @Query("SELECT l FROM Loan l WHERE l.status = :active AND l.dueDate < :today")
    List<Loan> findOverdue(@Param("today") LocalDate today, @Param("active") Loan.Status active);

    default List<Loan> findOverdue(LocalDate today) {
        return findOverdue(today, Loan.Status.ACTIVE);
    }

    @Query("""
        SELECT l.book.id, COUNT(l)
        FROM Loan l GROUP BY l.book.id ORDER BY COUNT(l) DESC
        """)
    List<Object[]> topIssuedBooks(Pageable pageable);
}
