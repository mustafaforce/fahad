package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.User;
import com.fahad.knowledge.domain.port.repository.UserRepository;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {

    private final SpringDataUserRepository jpa;

    @Override public User save(User user) { return jpa.save(user); }
    @Override public Optional<User> findById(Long id) { return jpa.findById(id); }
    @Override public Optional<User> findByUsername(String username) { return jpa.findByUsername(username); }
    @Override public Optional<User> findByEmail(String email) { return jpa.findByEmail(email); }
    @Override public boolean existsByUsername(String username) { return jpa.existsByUsername(username); }
    @Override public boolean existsByEmail(String email) { return jpa.existsByEmail(email); }
}
