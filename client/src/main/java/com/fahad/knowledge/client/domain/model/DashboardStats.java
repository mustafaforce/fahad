package com.fahad.knowledge.client.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DashboardStats(long totalBooks, long totalMembers, long activeLoans, long overdueLoans, BigDecimal unpaidFines) {}
