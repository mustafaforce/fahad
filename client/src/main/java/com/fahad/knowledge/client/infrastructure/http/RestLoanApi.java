package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.LoanDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.domain.port.LoanApi;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.Map;

public class RestLoanApi implements LoanApi {
    private final RestClient http;
    public RestLoanApi(RestClient http) { this.http = http; }

    @Override
    public Page<LoanDto> listByStatus(String status, int page, int size) {
        return http.get("/loans" + RestClient.query(Map.of("status", status, "page", page, "size", size)),
                new TypeReference<Page<LoanDto>>() {});
    }

    @Override
    public Page<LoanDto> listForMember(Long memberId, int page, int size) {
        return http.get("/loans/by-member/" + memberId + RestClient.query(Map.of("page", page, "size", size)),
                new TypeReference<Page<LoanDto>>() {});
    }

    @Override
    public LoanDto issue(Long bookId, Long memberId) {
        return http.post("/loans", Map.of("bookId", bookId, "memberId", memberId), LoanDto.class);
    }

    @Override public LoanDto returnLoan(Long loanId) { return http.post("/loans/" + loanId + "/return", null, LoanDto.class); }
    @Override public LoanDto renew(Long loanId) { return http.post("/loans/" + loanId + "/renew", null, LoanDto.class); }
    @Override public LoanDto markLost(Long loanId) { return http.post("/loans/" + loanId + "/lost", null, LoanDto.class); }
}
