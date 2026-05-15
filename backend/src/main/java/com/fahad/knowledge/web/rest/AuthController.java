package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.dto.AuthResult;
import com.fahad.knowledge.domain.port.service.AuthService;
import com.fahad.knowledge.web.dto.LoginRequest;
import com.fahad.knowledge.web.dto.RegisterRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResult> register(@Valid @RequestBody RegisterRequest req) {
        return ResponseEntity.ok(authService.register(req.toCommand()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResult> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req.toCommand()));
    }
}
