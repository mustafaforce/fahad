package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.AuthResult;
import com.fahad.knowledge.application.dto.LoginCommand;
import com.fahad.knowledge.application.dto.RegisterCommand;
import com.fahad.knowledge.domain.exception.DuplicateResourceException;
import com.fahad.knowledge.domain.exception.UnauthorizedException;
import com.fahad.knowledge.domain.model.Role;
import com.fahad.knowledge.domain.model.User;
import com.fahad.knowledge.domain.port.repository.RoleRepository;
import com.fahad.knowledge.domain.port.repository.UserRepository;
import com.fahad.knowledge.domain.port.service.AuthService;
import com.fahad.knowledge.domain.port.service.PasswordHasher;
import com.fahad.knowledge.domain.port.service.TokenIssuer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final String DEFAULT_ROLE = "MEMBER";

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordHasher hasher;
    private final TokenIssuer tokenIssuer;

    @Override
    @Transactional
    public AuthResult register(RegisterCommand cmd) {
        if (userRepo.existsByUsername(cmd.username())) {
            throw new DuplicateResourceException("Username taken: " + cmd.username());
        }
        if (userRepo.existsByEmail(cmd.email())) {
            throw new DuplicateResourceException("Email taken: " + cmd.email());
        }
        Role memberRole = roleRepo.findByName(DEFAULT_ROLE)
                .orElseThrow(() -> new IllegalStateException("Default role missing: " + DEFAULT_ROLE));

        User user = User.builder()
                .username(cmd.username())
                .email(cmd.email())
                .passwordHash(hasher.hash(cmd.password()))
                .fullName(cmd.fullName())
                .enabled(true)
                .roles(Set.of(memberRole))
                .build();
        userRepo.save(user);
        return tokenFor(user);
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResult login(LoginCommand cmd) {
        User user = userRepo.findByUsername(cmd.username())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        if (!user.isEnabled()) throw new UnauthorizedException("Account disabled");
        if (!hasher.matches(cmd.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        return tokenFor(user);
    }

    private AuthResult tokenFor(User user) {
        Set<String> roleNames = user.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
        TokenIssuer.Issued issued = tokenIssuer.issue(user.getUsername(), roleNames);
        return new AuthResult(issued.token(), issued.expiresInSeconds(), user.getUsername(), roleNames);
    }
}
