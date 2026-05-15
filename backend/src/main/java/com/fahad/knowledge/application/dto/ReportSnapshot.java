package com.fahad.knowledge.application.dto;

import java.math.BigDecimal;
import java.util.List;

public class ReportSnapshot {
    public record DashboardStats(long totalBooks, long totalMembers, long activeLoans, long overdueLoans, BigDecimal unpaidFines) {}
    public record TopBook(Long bookId, String title, String author, long issueCount) {}
    public record Defaulter(Long memberId, String memberName, String membershipNo, long overdueCount, BigDecimal unpaidFines) {}
    public record RevenueRange(java.time.Instant from, java.time.Instant to, BigDecimal totalFinesCollected) {}
    public record InventoryRow(Long bookId, String isbn, String title, int totalCopies, int availableCopies) {}
    public record InventoryReport(List<InventoryRow> rows, long totalTitles, long totalCopies) {}
}
