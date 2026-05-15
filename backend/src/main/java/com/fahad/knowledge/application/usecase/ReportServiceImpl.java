package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.ReportSnapshot;
import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.port.repository.BookRepository;
import com.fahad.knowledge.domain.port.repository.FineRepository;
import com.fahad.knowledge.domain.port.repository.LoanRepository;
import com.fahad.knowledge.domain.port.repository.MemberRepository;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;
    private final LoanRepository loanRepo;
    private final FineRepository fineRepo;

    @Override
    public ReportSnapshot.DashboardStats dashboard() {
        long totalBooks = bookRepo.count();
        long totalMembers = memberRepo.count();
        long activeLoans = loanRepo.findByStatus(Loan.Status.ACTIVE, PageQuery.of(0, 1)).totalElements();
        long overdueLoans = loanRepo.findOverdue(LocalDate.now()).size();
        BigDecimal unpaid = BigDecimal.ZERO;
        return new ReportSnapshot.DashboardStats(totalBooks, totalMembers, activeLoans, overdueLoans, unpaid);
    }

    @Override
    public List<ReportSnapshot.TopBook> topIssuedBooks(int limit) {
        return loanRepo.topIssuedBooks(limit).stream()
                .map(t -> {
                    var book = bookRepo.findById(t.bookId()).orElse(null);
                    return new ReportSnapshot.TopBook(
                            t.bookId(),
                            book == null ? "(deleted)" : book.getTitle(),
                            book == null ? "" : book.getAuthor(),
                            t.count());
                })
                .toList();
    }

    @Override
    public List<ReportSnapshot.Defaulter> defaulters() {
        var overdue = loanRepo.findOverdue(LocalDate.now());
        Map<Long, long[]> agg = new HashMap<>();
        for (var l : overdue) {
            agg.computeIfAbsent(l.getMember().getId(), k -> new long[]{0})[0]++;
        }
        List<ReportSnapshot.Defaulter> out = new ArrayList<>();
        for (var e : agg.entrySet()) {
            var member = memberRepo.findById(e.getKey()).orElse(null);
            if (member == null) continue;
            BigDecimal unpaid = fineRepo.sumUnpaidByMemberId(e.getKey());
            out.add(new ReportSnapshot.Defaulter(
                    member.getId(), member.getFullName(), member.getMembershipNo(),
                    e.getValue()[0], unpaid));
        }
        return out;
    }

    @Override
    public ReportSnapshot.InventoryReport inventory() {
        // For brevity: search all books with large page (could stream).
        var page = bookRepo.search(com.fahad.knowledge.domain.port.repository.BookSearchCriteria.all(),
                PageQuery.of(0, 200));
        List<ReportSnapshot.InventoryRow> rows = new ArrayList<>();
        long totalCopies = 0;
        for (var b : page.content()) {
            rows.add(new ReportSnapshot.InventoryRow(b.getId(), b.getIsbn(), b.getTitle(),
                    b.getTotalCopies(), b.getAvailableCopies()));
            totalCopies += b.getTotalCopies();
        }
        return new ReportSnapshot.InventoryReport(rows, page.totalElements(), totalCopies);
    }

    @Override
    public ReportSnapshot.RevenueRange revenue(Instant from, Instant to) {
        BigDecimal total = fineRepo.sumPaidBetween(from, to);
        return new ReportSnapshot.RevenueRange(from, to, total);
    }
}
