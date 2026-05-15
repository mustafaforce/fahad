package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.domain.model.Fine;
import com.fahad.knowledge.domain.model.Loan;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface FineService {
    /**
     * Calculate (and persist if positive) fine for a returned loan.
     * @return Optional present if fine was created.
     */
    Optional<Fine> calculateForReturn(Loan loan);

    Fine pay(Long fineId);
    List<Fine> listUnpaidForMember(Long memberId);
    BigDecimal totalUnpaidForMember(Long memberId);
}
