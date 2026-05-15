package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.MemberDto;
import com.fahad.knowledge.client.domain.model.Page;

import java.util.Map;

public interface MemberApi {
    Page<MemberDto> search(String q, int page, int size);
    MemberDto get(Long id);
    MemberDto create(Map<String, Object> payload);
    MemberDto update(Long id, Map<String, Object> payload);
    void suspend(Long id);
    void activate(Long id);
    void delete(Long id);
}
