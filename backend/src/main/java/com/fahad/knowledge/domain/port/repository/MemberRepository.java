package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Member;

import java.util.Optional;

public interface MemberRepository {
    Member save(Member member);
    Optional<Member> findById(Long id);
    Optional<Member> findByMembershipNo(String membershipNo);
    Optional<Member> findByEmail(String email);
    Optional<Member> findByUserId(Long userId);
    boolean existsByEmail(String email);
    boolean existsByMembershipNo(String membershipNo);
    Page<Member> search(String query, PageQuery page);
    long count();
    void deleteById(Long id);
}
