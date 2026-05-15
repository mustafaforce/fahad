package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.AuthResult;

public interface AuthApi {
    AuthResult login(String username, String password);
    AuthResult register(String username, String email, String password, String fullName);
}
