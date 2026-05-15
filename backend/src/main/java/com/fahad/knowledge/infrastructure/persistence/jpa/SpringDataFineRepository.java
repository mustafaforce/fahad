package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.Fine;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface SpringDataFineRepository extends JpaRepository<Fine, Long> {

    @EntityGraph(attributePaths = {"loan", "member"})
    @Override
    Optional<Fine> findById(Long id);

    @EntityGraph(attributePaths = {"loan", "member"})
    Optional<Fine> findByLoanId(Long loanId);

    @EntityGraph(attributePaths = {"loan", "member"})
    List<Fine> findByMemberIdAndPaid(Long memberId, boolean paid);

    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM Fine f WHERE f.member.id = :memberId AND f.paid = false")
    BigDecimal sumUnpaidByMemberId(@Param("memberId") Long memberId);

    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM Fine f WHERE f.paid = true AND f.paidAt BETWEEN :from AND :to")
    BigDecimal sumPaidBetween(@Param("from") Instant from, @Param("to") Instant to);
}
