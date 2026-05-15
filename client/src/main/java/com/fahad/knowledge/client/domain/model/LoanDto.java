package com.fahad.knowledge.client.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LoanDto(
        Long id, Long bookId, String bookTitle,
        Long memberId, String memberName,
        Instant issuedAt, LocalDate dueDate, Instant returnedAt,
        int renewalCount, String status
) {}
