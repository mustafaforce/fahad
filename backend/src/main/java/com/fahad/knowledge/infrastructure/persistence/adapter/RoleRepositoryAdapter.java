package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Role;
import com.fahad.knowledge.domain.port.repository.RoleRepository;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepository {

    private final SpringDataRoleRepository jpa;

    @Override public Optional<Role> findByName(String name) { return jpa.findByName(name); }
}
