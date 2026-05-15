package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Reservation;
import com.fahad.knowledge.domain.port.repository.ReservationRepository;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ReservationRepositoryAdapter implements ReservationRepository {

    private final SpringDataReservationRepository jpa;

    @Override public Reservation save(Reservation r) { return jpa.save(r); }
    @Override public Optional<Reservation> findById(Long id) { return jpa.findById(id); }

    @Override
    public List<Reservation> findPendingByBookId(Long bookId) {
        return jpa.findByBookIdAndStatusOrderByReservedAtAsc(bookId, Reservation.Status.PENDING);
    }

    @Override public List<Reservation> findByMemberId(Long memberId) { return jpa.findByMemberId(memberId); }

    @Override
    public boolean existsPendingByMemberAndBook(Long memberId, Long bookId) {
        return jpa.existsByMemberIdAndBookIdAndStatus(memberId, bookId, Reservation.Status.PENDING);
    }
}
