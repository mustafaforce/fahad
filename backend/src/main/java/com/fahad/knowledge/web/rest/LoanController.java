package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.dto.IssueLoanCommand;
import com.fahad.knowledge.application.mapper.LoanMapper;
import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.LoanService;
import com.fahad.knowledge.infrastructure.security.CurrentUserProvider;
import com.fahad.knowledge.web.dto.IssueLoanRequest;
import com.fahad.knowledge.web.dto.LoanResponse;
import com.fahad.knowledge.web.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService service;
    private final LoanMapper mapper;
    private final CurrentUserProvider currentUser;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public PageResponse<LoanResponse> listByStatus(
            @RequestParam(defaultValue = "ACTIVE") Loan.Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return PageResponse.from(service.listByStatus(status, PageQuery.of(page, size)), mapper::toResponse);
    }

    @GetMapping("/by-member/{memberId}")
    public PageResponse<LoanResponse> listForMember(
            @PathVariable Long memberId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return PageResponse.from(service.listByMember(memberId, PageQuery.of(page, size)), mapper::toResponse);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<LoanResponse> issue(@Valid @RequestBody IssueLoanRequest req) {
        var cmd = new IssueLoanCommand(req.bookId(), req.memberId(), currentUser.currentUserId());
        return ResponseEntity.ok(mapper.toResponse(service.issue(cmd)));
    }

    @PostMapping("/{loanId}/return")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public LoanResponse returnLoan(@PathVariable Long loanId) {
        return mapper.toResponse(service.returnLoan(loanId, currentUser.currentUserId()));
    }

    @PostMapping("/{loanId}/renew")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN','MEMBER')")
    public LoanResponse renew(@PathVariable Long loanId) {
        return mapper.toResponse(service.renew(loanId));
    }

    @PostMapping("/{loanId}/lost")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public LoanResponse markLost(@PathVariable Long loanId) {
        return mapper.toResponse(service.markLost(loanId));
    }
}
