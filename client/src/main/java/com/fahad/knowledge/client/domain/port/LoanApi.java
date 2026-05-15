package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.LoanDto;
import com.fahad.knowledge.client.domain.model.Page;

public interface LoanApi {
    Page<LoanDto> listByStatus(String status, int page, int size);
    Page<LoanDto> listForMember(Long memberId, int page, int size);
    LoanDto issue(Long bookId, Long memberId);
    LoanDto returnLoan(Long loanId);
    LoanDto renew(Long loanId);
    LoanDto markLost(Long loanId);
}
