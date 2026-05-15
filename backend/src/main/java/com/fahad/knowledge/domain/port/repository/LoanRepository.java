package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Loan;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    Loan save(Loan loan);
    Optional<Loan> findById(Long id);
    List<Loan> findActiveByMemberId(Long memberId);
    long countActiveByMemberId(Long memberId);
    Page<Loan> findByStatus(Loan.Status status, PageQuery page);
    Page<Loan> findByMemberId(Long memberId, PageQuery page);
    List<Loan> findOverdue(LocalDate today);
    List<TopBookCount> topIssuedBooks(int limit);

    record TopBookCount(Long bookId, long count) {}
}
