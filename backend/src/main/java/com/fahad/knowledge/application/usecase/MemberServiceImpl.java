package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.MemberCommand;
import com.fahad.knowledge.domain.exception.DuplicateResourceException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.domain.port.repository.MemberRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository repo;

    @Override
    @Transactional
    public Member create(MemberCommand cmd) {
        if (repo.existsByEmail(cmd.email())) {
            throw new DuplicateResourceException("Email already used: " + cmd.email());
        }
        String memberNo = generateMembershipNo();
        Member m = Member.builder()
                .membershipNo(memberNo)
                .fullName(cmd.fullName())
                .email(cmd.email())
                .phone(cmd.phone())
                .address(cmd.address())
                .memberType(cmd.memberType() == null ? Member.MemberType.STUDENT : cmd.memberType())
                .status(Member.Status.ACTIVE)
                .expiresAt(cmd.expiresAt())
                .build();
        return repo.save(m);
    }

    @Override
    @Transactional
    public Member update(Long id, MemberCommand cmd) {
        Member m = getById(id);
        if (!m.getEmail().equals(cmd.email()) && repo.existsByEmail(cmd.email())) {
            throw new DuplicateResourceException("Email already used: " + cmd.email());
        }
        m.setFullName(cmd.fullName());
        m.setEmail(cmd.email());
        m.setPhone(cmd.phone());
        m.setAddress(cmd.address());
        if (cmd.memberType() != null) m.setMemberType(cmd.memberType());
        m.setExpiresAt(cmd.expiresAt());
        return repo.save(m);
    }

    @Override
    @Transactional(readOnly = true)
    public Member getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Member", id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Member> search(String query, PageQuery page) { return repo.search(query, page); }

    @Override
    @Transactional
    public void suspend(Long id) {
        Member m = getById(id);
        m.setStatus(Member.Status.SUSPENDED);
        repo.save(m);
    }

    @Override
    @Transactional
    public void activate(Long id) {
        Member m = getById(id);
        m.setStatus(Member.Status.ACTIVE);
        repo.save(m);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (repo.findById(id).isEmpty()) throw new ResourceNotFoundException("Member", id);
        repo.deleteById(id);
    }

    private String generateMembershipNo() {
        String candidate;
        do {
            candidate = "MEM-" + System.currentTimeMillis() % 10_000_000L;
        } while (repo.existsByMembershipNo(candidate));
        return candidate;
    }
}
