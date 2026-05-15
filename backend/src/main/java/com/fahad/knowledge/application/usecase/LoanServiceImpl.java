package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.IssueLoanCommand;
import com.fahad.knowledge.domain.exception.BusinessRuleException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.domain.model.User;
import com.fahad.knowledge.domain.port.repository.BookRepository;
import com.fahad.knowledge.domain.port.repository.LoanRepository;
import com.fahad.knowledge.domain.port.repository.MemberRepository;
import com.fahad.knowledge.domain.port.repository.Page;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.repository.UserRepository;
import com.fahad.knowledge.domain.port.service.FineService;
import com.fahad.knowledge.domain.port.service.LoanService;
import com.fahad.knowledge.infrastructure.config.LibraryProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final UserRepository userRepo;
    private final FineService fineService;
    private final LibraryProperties props;

    @Override
    @Transactional
    public Loan issue(IssueLoanCommand cmd) {
        Book book = bookRepo.findById(cmd.bookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book", cmd.bookId()));
        Member member = memberRepo.findById(cmd.memberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member", cmd.memberId()));

        if (member.getStatus() != Member.Status.ACTIVE) {
            throw new BusinessRuleException("Member is not active: " + member.getStatus());
        }
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessRuleException("No copies available for: " + book.getTitle());
        }
        long activeCount = loanRepo.countActiveByMemberId(member.getId());
        int max = props.maxBooksFor(member.getMemberType());
        if (activeCount >= max) {
            throw new BusinessRuleException("Member reached loan limit (" + max + ")");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepo.save(book);

        User issuedBy = cmd.issuedByUserId() == null ? null
                : userRepo.findById(cmd.issuedByUserId()).orElse(null);

        Loan loan = Loan.builder()
                .book(book)
                .member(member)
                .issuedBy(issuedBy)
                .dueDate(LocalDate.now().plusDays(props.loanPeriodDays()))
                .renewalCount(0)
                .status(Loan.Status.ACTIVE)
                .build();
        return loanRepo.save(loan);
    }

    @Override
    @Transactional
    public Loan returnLoan(Long loanId, Long actorUserId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));
        if (loan.getStatus() == Loan.Status.RETURNED) {
            throw new BusinessRuleException("Loan already returned");
        }
        loan.setReturnedAt(Instant.now());
        loan.setStatus(Loan.Status.RETURNED);

        Book book = loan.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepo.save(book);

        Loan saved = loanRepo.save(loan);
        fineService.calculateForReturn(saved);
        return saved;
    }

    @Override
    @Transactional
    public Loan renew(Long loanId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));
        if (loan.getStatus() != Loan.Status.ACTIVE) {
            throw new BusinessRuleException("Only active loans can be renewed");
        }
        if (loan.getRenewalCount() >= props.maxRenewals()) {
            throw new BusinessRuleException("Renewal limit reached (" + props.maxRenewals() + ")");
        }
        loan.setRenewalCount(loan.getRenewalCount() + 1);
        loan.setDueDate(loan.getDueDate().plusDays(props.loanPeriodDays()));
        return loanRepo.save(loan);
    }

    @Override
    @Transactional
    public Loan markLost(Long loanId) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", loanId));
        loan.setStatus(Loan.Status.LOST);
        return loanRepo.save(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Loan> listByStatus(Loan.Status status, PageQuery page) {
        return loanRepo.findByStatus(status, page);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Loan> listByMember(Long memberId, PageQuery page) {
        return loanRepo.findByMemberId(memberId, page);
    }
}
