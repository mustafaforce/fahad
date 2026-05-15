package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.AuthResult;
import com.fahad.knowledge.application.dto.LoginCommand;
import com.fahad.knowledge.application.dto.RegisterCommand;

public interface AuthService {
    AuthResult register(RegisterCommand cmd);
    AuthResult login(LoginCommand cmd);
}
