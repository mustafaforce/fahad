package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.AuditLog;

public interface AuditLogRepository {
    AuditLog save(AuditLog log);
    Page<AuditLog> findAll(PageQuery page);
}
