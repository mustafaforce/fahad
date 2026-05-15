package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAuditLogRepository extends JpaRepository<AuditLog, Long> {
}
