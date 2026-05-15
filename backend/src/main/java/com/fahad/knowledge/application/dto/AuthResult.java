package com.fahad.knowledge.application.dto;

import java.util.Set;

public record AuthResult(String accessToken, long expiresIn, String username, Set<String> roles) {}
