package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.DashboardStats;

import java.util.List;
import java.util.Map;

public interface ReportApi {
    DashboardStats dashboard();
    List<Map<String, Object>> topBooks(int limit);
    List<Map<String, Object>> defaulters();
}
