package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Reservation;
import com.fahad.knowledge.web.dto.ReservationResponse;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {
    public ReservationResponse toResponse(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getBook().getId(), r.getBook().getTitle(),
                r.getMember().getId(),
                r.getReservedAt(), r.getExpiresAt(), r.getStatus());
    }
}
