package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.domain.exception.BusinessRuleException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Book;
import com.fahad.knowledge.domain.model.Member;
import com.fahad.knowledge.domain.model.Reservation;
import com.fahad.knowledge.domain.port.repository.BookRepository;
import com.fahad.knowledge.domain.port.repository.MemberRepository;
import com.fahad.knowledge.domain.port.repository.ReservationRepository;
import com.fahad.knowledge.domain.port.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository repo;
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;

    @Override
    @Transactional
    public Reservation reserve(Long bookId, Long memberId) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book", bookId));
        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new ResourceNotFoundException("Member", memberId));
        if (book.getAvailableCopies() > 0) {
            throw new BusinessRuleException("Book is available — no reservation needed");
        }
        if (repo.existsPendingByMemberAndBook(memberId, bookId)) {
            throw new BusinessRuleException("Member already has a pending reservation for this book");
        }
        Reservation r = Reservation.builder()
                .book(book)
                .member(member)
                .expiresAt(Instant.now().plus(7, ChronoUnit.DAYS))
                .status(Reservation.Status.PENDING)
                .build();
        return repo.save(r);
    }

    @Override
    @Transactional
    public Reservation cancel(Long reservationId) {
        Reservation r = repo.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        if (r.getStatus() != Reservation.Status.PENDING) {
            throw new BusinessRuleException("Only pending reservations can be cancelled");
        }
        r.setStatus(Reservation.Status.CANCELLED);
        return repo.save(r);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> listForMember(Long memberId) { return repo.findByMemberId(memberId); }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> listPendingForBook(Long bookId) { return repo.findPendingByBookId(bookId); }
}
