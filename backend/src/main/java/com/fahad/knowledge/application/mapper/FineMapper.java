package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Fine;
import com.fahad.knowledge.web.dto.FineResponse;
import org.springframework.stereotype.Component;

@Component
public class FineMapper {
    public FineResponse toResponse(Fine f) {
        return new FineResponse(
                f.getId(), f.getLoan().getId(), f.getMember().getId(),
                f.getAmount(), f.isPaid(), f.getPaidAt(), f.getCreatedAt());
    }
}
