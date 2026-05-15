package com.fahad.knowledge.client.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MemberDto(
        Long id, String membershipNo, String fullName, String email,
        String phone, String address, String memberType, String status,
        Instant joinedAt, LocalDate expiresAt
) {}
