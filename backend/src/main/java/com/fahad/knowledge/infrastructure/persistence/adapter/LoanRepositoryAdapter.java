package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.port.repository.LoanRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataLoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LoanRepositoryAdapter implements LoanRepository {

    private final SpringDataLoanRepository jpa;

    @Override public Loan save(Loan l) { return jpa.save(l); }
    @Override public Optional<Loan> findById(Long id) { return jpa.findById(id); }

    @Override
    public List<Loan> findActiveByMemberId(Long memberId) {
        return jpa.findByMemberIdAndStatus(memberId, Loan.Status.ACTIVE);
    }

    @Override
    public long countActiveByMemberId(Long memberId) {
        return jpa.countByMemberIdAndStatus(memberId, Loan.Status.ACTIVE);
    }

    @Override
    public Page<Loan> findByStatus(Loan.Status status, PageQuery page) {
        return PageMapper.toDomain(jpa.findByStatus(status, PageMapper.toPageable(page)));
    }

    @Override
    public Page<Loan> findByMemberId(Long memberId, PageQuery page) {
        return PageMapper.toDomain(jpa.findByMemberId(memberId, PageMapper.toPageable(page)));
    }

    @Override
    public List<Loan> findOverdue(LocalDate today) {
        return jpa.findOverdue(today);
    }

    @Override
    public List<TopBookCount> topIssuedBooks(int limit) {
        return jpa.topIssuedBooks(PageRequest.of(0, limit))
                .stream()
                .map(arr -> new TopBookCount((Long) arr[0], ((Number) arr[1]).longValue()))
                .toList();
    }
}
