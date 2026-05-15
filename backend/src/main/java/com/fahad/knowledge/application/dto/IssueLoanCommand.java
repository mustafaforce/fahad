package com.fahad.knowledge.application.dto;

public record IssueLoanCommand(Long bookId, Long memberId, Long issuedByUserId) {}
