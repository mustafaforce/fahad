package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.web.dto.LoanResponse;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
    public LoanResponse toResponse(Loan l) {
        return new LoanResponse(
                l.getId(),
                l.getBook().getId(), l.getBook().getTitle(),
                l.getMember().getId(), l.getMember().getFullName(),
                l.getIssuedAt(), l.getDueDate(), l.getReturnedAt(),
                l.getRenewalCount() == null ? 0 : l.getRenewalCount(),
                l.getStatus());
    }
}
