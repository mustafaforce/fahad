package com.fahad.knowledge.infrastructure.security;

import com.fahad.knowledge.domain.port.service.PasswordHasher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordHasher implements PasswordHasher {

    private final PasswordEncoder encoder;

    public BCryptPasswordHasher(PasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override public String hash(String raw) { return encoder.encode(raw); }
    @Override public boolean matches(String raw, String hashed) { return encoder.matches(raw, hashed); }
}
