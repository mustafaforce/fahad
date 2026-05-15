package com.fahad.knowledge.client.domain.port;

import com.fahad.knowledge.client.domain.model.CategoryDto;

import java.util.List;
import java.util.Map;

public interface CategoryApi {
    List<CategoryDto> all();
    CategoryDto create(Map<String, Object> payload);
    CategoryDto update(Long id, Map<String, Object> payload);
    void delete(Long id);
}
