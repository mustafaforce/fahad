package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.IssueLoanCommand;
import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;

public interface LoanService {
    Loan issue(IssueLoanCommand cmd);
    Loan returnLoan(Long loanId, Long actorUserId);
    Loan renew(Long loanId);
    Loan markLost(Long loanId);
    Page<Loan> listByStatus(Loan.Status status, PageQuery page);
    Page<Loan> listByMember(Long memberId, PageQuery page);
}
