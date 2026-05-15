package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.dto.ReportSnapshot;
import com.fahad.knowledge.domain.port.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
public class ReportController {

    private final ReportService reports;

    @GetMapping("/dashboard")
    public ReportSnapshot.DashboardStats dashboard() { return reports.dashboard(); }

    @GetMapping("/top-books")
    public List<ReportSnapshot.TopBook> topBooks(@RequestParam(defaultValue = "10") int limit) {
        return reports.topIssuedBooks(limit);
    }

    @GetMapping("/defaulters")
    public List<ReportSnapshot.Defaulter> defaulters() { return reports.defaulters(); }

    @GetMapping("/inventory")
    public ReportSnapshot.InventoryReport inventory() { return reports.inventory(); }

    @GetMapping("/revenue")
    public ReportSnapshot.RevenueRange revenue(@RequestParam Instant from, @RequestParam Instant to) {
        return reports.revenue(from, to);
    }
}
