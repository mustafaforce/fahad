package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    Reservation save(Reservation reservation);
    Optional<Reservation> findById(Long id);
    List<Reservation> findPendingByBookId(Long bookId);
    List<Reservation> findByMemberId(Long memberId);
    boolean existsPendingByMemberAndBook(Long memberId, Long bookId);
}
