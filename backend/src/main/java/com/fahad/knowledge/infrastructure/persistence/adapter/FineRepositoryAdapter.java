package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Fine;
import com.fahad.knowledge.domain.port.repository.FineRepository;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataFineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class FineRepositoryAdapter implements FineRepository {

    private final SpringDataFineRepository jpa;

    @Override public Fine save(Fine f) { return jpa.save(f); }
    @Override public Optional<Fine> findById(Long id) { return jpa.findById(id); }
    @Override public Optional<Fine> findByLoanId(Long loanId) { return jpa.findByLoanId(loanId); }
    @Override public List<Fine> findByMemberIdAndPaid(Long memberId, boolean paid) {
        return jpa.findByMemberIdAndPaid(memberId, paid);
    }
    @Override public BigDecimal sumUnpaidByMemberId(Long memberId) {
        return jpa.sumUnpaidByMemberId(memberId);
    }
    @Override public BigDecimal sumPaidBetween(Instant from, Instant to) {
        return jpa.sumPaidBetween(from, to);
    }
}
