package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.DashboardStats;
import com.fahad.knowledge.client.domain.port.ReportApi;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;
import java.util.Map;

public class RestReportApi implements ReportApi {
    private final RestClient http;
    public RestReportApi(RestClient http) { this.http = http; }

    @Override
    public DashboardStats dashboard() { return http.get("/reports/dashboard", DashboardStats.class); }

    @Override
    public List<Map<String, Object>> topBooks(int limit) {
        return http.get("/reports/top-books?limit=" + limit,
                new TypeReference<List<Map<String, Object>>>() {});
    }

    @Override
    public List<Map<String, Object>> defaulters() {
        return http.get("/reports/defaulters",
                new TypeReference<List<Map<String, Object>>>() {});
    }
}
