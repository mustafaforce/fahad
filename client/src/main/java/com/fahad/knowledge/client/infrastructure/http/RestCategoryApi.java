package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.CategoryDto;
import com.fahad.knowledge.client.domain.port.CategoryApi;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.List;
import java.util.Map;

public class RestCategoryApi implements CategoryApi {
    private final RestClient http;
    public RestCategoryApi(RestClient http) { this.http = http; }

    @Override
    public List<CategoryDto> all() {
        return http.get("/categories", new TypeReference<List<CategoryDto>>() {});
    }

    @Override
    public CategoryDto create(Map<String, Object> payload) {
        return http.post("/categories", payload, CategoryDto.class);
    }

    @Override
    public CategoryDto update(Long id, Map<String, Object> payload) {
        return http.put("/categories/" + id, payload, CategoryDto.class);
    }

    @Override
    public void delete(Long id) { http.delete("/categories/" + id); }
}
