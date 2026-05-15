package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.domain.model.Reservation;

import java.time.Instant;

public record ReservationResponse(
        Long id,
        Long bookId,
        String bookTitle,
        Long memberId,
        Instant reservedAt,
        Instant expiresAt,
        Reservation.Status status
) {}
