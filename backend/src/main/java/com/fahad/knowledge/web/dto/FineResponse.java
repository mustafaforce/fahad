package com.fahad.knowledge.web.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record FineResponse(
        Long id,
        Long loanId,
        Long memberId,
        BigDecimal amount,
        boolean paid,
        Instant paidAt,
        Instant createdAt
) {}
