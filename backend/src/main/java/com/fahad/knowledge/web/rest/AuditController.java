package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.domain.model.AuditLog;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AuditController {

    private final AuditService service;

    @GetMapping
    public Map<String, Object> list(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "50") int size) {
        var p = service.list(PageQuery.of(page, size));
        List<Map<String, Object>> content = p.content().stream().map(this::toRow).toList();
        return Map.of("content", content, "page", p.page(), "size", p.size(),
                "totalElements", p.totalElements(), "totalPages", p.totalPages());
    }

    private Map<String, Object> toRow(AuditLog l) {
        return Map.of(
                "id", l.getId(),
                "userId", l.getUser() == null ? null : l.getUser().getId(),
                "action", l.getAction(),
                "entity", l.getEntity() == null ? "" : l.getEntity(),
                "entityId", l.getEntityId() == null ? "" : l.getEntityId(),
                "createdAt", l.getCreatedAt(),
                "detail", l.getDetail() == null ? "" : l.getDetail());
    }
}
