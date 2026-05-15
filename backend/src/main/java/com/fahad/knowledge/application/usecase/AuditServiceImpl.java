package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.domain.model.AuditLog;
import com.fahad.knowledge.domain.model.User;
import com.fahad.knowledge.domain.port.repository.AuditLogRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.repository.UserRepository;
import com.fahad.knowledge.domain.port.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditRepo;
    private final UserRepository userRepo;

    @Override
    @Transactional
    public void record(Long userId, String action, String entity, String entityId, String detail) {
        User user = userId == null ? null : userRepo.findById(userId).orElse(null);
        AuditLog log = AuditLog.builder()
                .user(user).action(action).entity(entity).entityId(entityId).detail(detail)
                .build();
        auditRepo.save(log);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AuditLog> list(PageQuery page) { return auditRepo.findAll(page); }
}
