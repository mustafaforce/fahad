package com.fahad.knowledge.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;

@ConfigurationProperties(prefix = "app.library")
public record LibraryProperties(
        int loanPeriodDays,
        int maxBooksStudent,
        int maxBooksFaculty,
        int maxBooksGuest,
        BigDecimal finePerDay,
        int maxRenewals
) {
    public int maxBooksFor(com.fahad.knowledge.domain.model.Member.MemberType type) {
        return switch (type) {
            case STUDENT -> maxBooksStudent;
            case FACULTY -> maxBooksFaculty;
            case GUEST -> maxBooksGuest;
        };
    }
}
