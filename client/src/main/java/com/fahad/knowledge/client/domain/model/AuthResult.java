package com.fahad.knowledge.client.domain.model;

import java.util.Set;

public record AuthResult(String accessToken, long expiresIn, String username, Set<String> roles) {}
