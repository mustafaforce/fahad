package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.web.dto.MemberResponse;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {
    public MemberResponse toResponse(Member m) {
        return new MemberResponse(
                m.getId(), m.getMembershipNo(), m.getFullName(), m.getEmail(),
                m.getPhone(), m.getAddress(), m.getMemberType(), m.getStatus(),
                m.getJoinedAt(), m.getExpiresAt());
    }
}
