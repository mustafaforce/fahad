package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.domain.model.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation reserve(Long bookId, Long memberId);
    Reservation cancel(Long reservationId);
    List<Reservation> listForMember(Long memberId);
    List<Reservation> listPendingForBook(Long bookId);
}
