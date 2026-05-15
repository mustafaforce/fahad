package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Fine;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface FineRepository {
    Fine save(Fine fine);
    Optional<Fine> findById(Long id);
    Optional<Fine> findByLoanId(Long loanId);
    List<Fine> findByMemberIdAndPaid(Long memberId, boolean paid);
    BigDecimal sumUnpaidByMemberId(Long memberId);
    BigDecimal sumPaidBetween(java.time.Instant from, java.time.Instant to);
}
