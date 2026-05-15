package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.application.dto.MemberCommand;
import com.fahad.knowledge.domain.model.Member;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record MemberRequest(
        @NotBlank @Size(max = 128) String fullName,
        @NotBlank @Email String email,
        @Size(max = 32) String phone,
        @Size(max = 255) String address,
        Member.MemberType memberType,
        LocalDate expiresAt
) {
    public MemberCommand toCommand() {
        return new MemberCommand(fullName, email, phone, address, memberType, expiresAt);
    }
}
