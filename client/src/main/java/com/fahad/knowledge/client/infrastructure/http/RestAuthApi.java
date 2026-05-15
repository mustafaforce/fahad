package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.AuthResult;
import com.fahad.knowledge.client.domain.port.AuthApi;

import java.util.Map;

public class RestAuthApi implements AuthApi {
    private final RestClient http;
    public RestAuthApi(RestClient http) { this.http = http; }

    @Override
    public AuthResult login(String username, String password) {
        return http.post("/auth/login", Map.of("username", username, "password", password), AuthResult.class);
    }

    @Override
    public AuthResult register(String username, String email, String password, String fullName) {
        return http.post("/auth/register",
                Map.of("username", username, "email", email, "password", password, "fullName", fullName),
                AuthResult.class);
    }
}
