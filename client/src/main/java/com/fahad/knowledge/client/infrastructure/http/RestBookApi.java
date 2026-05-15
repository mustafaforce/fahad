package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.BookDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.domain.port.BookApi;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.LinkedHashMap;
import java.util.Map;

public class RestBookApi implements BookApi {
    private final RestClient http;
    public RestBookApi(RestClient http) { this.http = http; }

    @Override
    public Page<BookDto> search(String q, Long categoryId, boolean onlyAvailable, int page, int size) {
        Map<String, Object> params = new LinkedHashMap<>();
        if (q != null && !q.isBlank()) params.put("q", q);
        if (categoryId != null) params.put("categoryId", categoryId);
        params.put("onlyAvailable", onlyAvailable);
        params.put("page", page);
        params.put("size", size);
        return http.get("/books" + RestClient.query(params), new TypeReference<Page<BookDto>>() {});
    }

    @Override
    public BookDto get(Long id) { return http.get("/books/" + id, BookDto.class); }

    @Override
    public BookDto create(Map<String, Object> payload) { return http.post("/books", payload, BookDto.class); }

    @Override
    public BookDto update(Long id, Map<String, Object> payload) {
        return http.put("/books/" + id, payload, BookDto.class);
    }

    @Override
    public void delete(Long id) { http.delete("/books/" + id); }
}
