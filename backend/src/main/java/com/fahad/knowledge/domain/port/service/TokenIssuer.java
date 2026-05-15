package com.fahad.knowledge.domain.port.service;

import java.util.Set;

public interface TokenIssuer {
    Issued issue(String username, Set<String> roles);
    record Issued(String token, long expiresInSeconds) {}
}
