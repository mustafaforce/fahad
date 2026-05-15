package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.AuditLog;
import com.fahad.knowledge.domain.port.repository.AuditLogRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataAuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditLogRepositoryAdapter implements AuditLogRepository {

    private final SpringDataAuditLogRepository jpa;

    @Override public AuditLog save(AuditLog log) { return jpa.save(log); }

    @Override
    public Page<AuditLog> findAll(PageQuery page) {
        return PageMapper.toDomain(jpa.findAll(PageMapper.toPageable(page)));
    }
}
