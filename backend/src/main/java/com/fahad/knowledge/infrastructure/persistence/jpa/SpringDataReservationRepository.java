package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.Reservation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataReservationRepository extends JpaRepository<Reservation, Long> {

    @EntityGraph(attributePaths = {"book", "member"})
    @Override
    Optional<Reservation> findById(Long id);

    @EntityGraph(attributePaths = {"book", "member"})
    List<Reservation> findByBookIdAndStatusOrderByReservedAtAsc(Long bookId, Reservation.Status status);

    @EntityGraph(attributePaths = {"book", "member"})
    List<Reservation> findByMemberId(Long memberId);

    boolean existsByMemberIdAndBookIdAndStatus(Long memberId, Long bookId, Reservation.Status status);
}
