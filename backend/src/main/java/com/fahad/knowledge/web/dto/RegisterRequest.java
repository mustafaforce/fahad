package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.application.dto.RegisterCommand;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Size(min = 3, max = 64) String username,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, max = 100) String password,
        @NotBlank @Size(max = 128) String fullName
) {
    public RegisterCommand toCommand() { return new RegisterCommand(username, email, password, fullName); }
}
