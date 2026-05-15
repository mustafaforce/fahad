package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.ReportSnapshot;

import java.time.Instant;
import java.util.List;

public interface ReportService {
    ReportSnapshot.DashboardStats dashboard();
    List<ReportSnapshot.TopBook> topIssuedBooks(int limit);
    List<ReportSnapshot.Defaulter> defaulters();
    ReportSnapshot.InventoryReport inventory();
    ReportSnapshot.RevenueRange revenue(Instant from, Instant to);
}
