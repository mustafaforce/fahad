package com.fahad.knowledge.infrastructure.persistence.jpa;

import com.fahad.knowledge.domain.model.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SpringDataMemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByMembershipNo(String membershipNo);
    Optional<Member> findByEmail(String email);
    Optional<Member> findByUserId(Long userId);
    boolean existsByEmail(String email);
    boolean existsByMembershipNo(String membershipNo);

    @Query("""
        SELECT m FROM Member m
        WHERE :q IS NULL OR LOWER(m.fullName) LIKE LOWER(CONCAT('%', :q, '%'))
            OR LOWER(m.email) LIKE LOWER(CONCAT('%', :q, '%'))
            OR m.membershipNo LIKE CONCAT('%', :q, '%')
        """)
    Page<Member> search(@Param("q") String q, Pageable pageable);
}
