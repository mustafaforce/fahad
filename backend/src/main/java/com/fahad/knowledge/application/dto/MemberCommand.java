package com.fahad.knowledge.application.dto;

import com.fahad.knowledge.domain.model.Member;

import java.time.LocalDate;

public record MemberCommand(
        String fullName,
        String email,
        String phone,
        String address,
        Member.MemberType memberType,
        LocalDate expiresAt
) {}
