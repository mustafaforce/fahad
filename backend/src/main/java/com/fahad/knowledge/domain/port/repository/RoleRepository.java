package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Role;

import java.util.Optional;

public interface RoleRepository {
    Optional<Role> findByName(String name);
}
