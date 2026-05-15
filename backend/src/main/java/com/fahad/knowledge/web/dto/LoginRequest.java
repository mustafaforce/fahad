package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.application.dto.LoginCommand;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(@NotBlank String username, @NotBlank String password) {
    public LoginCommand toCommand() { return new LoginCommand(username, password); }
}
