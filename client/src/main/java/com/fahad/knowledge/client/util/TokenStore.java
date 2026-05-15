package com.fahad.knowledge.client.util;

import java.util.Set;

public class TokenStore {
    private String token;
    private String username;
    private Set<String> roles = Set.of();

    public void set(String token, String username, Set<String> roles) {
        this.token = token;
        this.username = username;
        this.roles = roles == null ? Set.of() : roles;
    }

    public void clear() { token = null; username = null; roles = Set.of(); }

    public String token() { return token; }
    public String username() { return username; }
    public Set<String> roles() { return roles; }
    public boolean isAuthenticated() { return token != null; }
    public boolean hasRole(String role) { return roles.contains(role); }
}
