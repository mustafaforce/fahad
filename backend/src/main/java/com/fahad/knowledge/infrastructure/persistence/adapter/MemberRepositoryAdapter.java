package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.domain.port.repository.MemberRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class MemberRepositoryAdapter implements MemberRepository {

    private final SpringDataMemberRepository jpa;

    @Override public Member save(Member m) { return jpa.save(m); }
    @Override public Optional<Member> findById(Long id) { return jpa.findById(id); }
    @Override public Optional<Member> findByMembershipNo(String no) { return jpa.findByMembershipNo(no); }
    @Override public Optional<Member> findByEmail(String email) { return jpa.findByEmail(email); }
    @Override public Optional<Member> findByUserId(Long userId) { return jpa.findByUserId(userId); }
    @Override public boolean existsByEmail(String email) { return jpa.existsByEmail(email); }
    @Override public boolean existsByMembershipNo(String no) { return jpa.existsByMembershipNo(no); }

    @Override
    public Page<Member> search(String query, PageQuery page) {
        return PageMapper.toDomain(jpa.search(query, PageMapper.toPageable(page)));
    }

    @Override public long count() { return jpa.count(); }
    @Override public void deleteById(Long id) { jpa.deleteById(id); }
}
