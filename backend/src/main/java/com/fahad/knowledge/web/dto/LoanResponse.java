package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.domain.model.Loan;

import java.time.Instant;
import java.time.LocalDate;

public record LoanResponse(
        Long id,
        Long bookId,
        String bookTitle,
        Long memberId,
        String memberName,
        Instant issuedAt,
        LocalDate dueDate,
        Instant returnedAt,
        int renewalCount,
        Loan.Status status
) {}
