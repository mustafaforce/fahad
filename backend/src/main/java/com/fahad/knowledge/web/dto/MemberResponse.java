package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.domain.model.Member;

import java.time.Instant;
import java.time.LocalDate;

public record MemberResponse(
        Long id,
        String membershipNo,
        String fullName,
        String email,
        String phone,
        String address,
        Member.MemberType memberType,
        Member.Status status,
        Instant joinedAt,
        LocalDate expiresAt
) {}
