package com.fahad.knowledge.infrastructure.security;

import com.fahad.knowledge.domain.port.service.TokenIssuer;
import com.fahad.knowledge.infrastructure.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Component
public class JwtTokenService implements TokenIssuer {

    private final JwtProperties props;
    private final SecretKey key;

    public JwtTokenService(JwtProperties props) {
        this.props = props;
        byte[] decoded;
        try {
            decoded = Base64.getDecoder().decode(props.secret());
        } catch (IllegalArgumentException e) {
            decoded = props.secret().getBytes(StandardCharsets.UTF_8);
        }
        this.key = Keys.hmacShaKeyFor(decoded);
    }

    @Override
    public Issued issue(String username, Set<String> roles) {
        long now = System.currentTimeMillis();
        Date exp = new Date(now + props.expirationMs());
        String token = Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(new Date(now))
                .expiration(exp)
                .signWith(key)
                .compact();
        return new Issued(token, props.expirationMs() / 1000);
    }

    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
    }

    public String getUsername(String token) { return parse(token).getSubject(); }

    @SuppressWarnings("unchecked")
    public List<String> getRoles(String token) {
        Object raw = parse(token).get("roles");
        if (raw instanceof List<?> list) return (List<String>) list;
        return List.of();
    }
}
