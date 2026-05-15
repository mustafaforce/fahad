package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.MemberCommand;
import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;

public interface MemberService {
    Member create(MemberCommand cmd);
    Member update(Long id, MemberCommand cmd);
    Member getById(Long id);
    Page<Member> search(String query, PageQuery page);
    void suspend(Long id);
    void activate(Long id);
    void delete(Long id);
}
