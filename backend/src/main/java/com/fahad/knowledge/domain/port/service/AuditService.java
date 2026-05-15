package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.domain.model.AuditLog;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;

public interface AuditService {
    void record(Long userId, String action, String entity, String entityId, String detail);
    Page<AuditLog> list(PageQuery page);
}
