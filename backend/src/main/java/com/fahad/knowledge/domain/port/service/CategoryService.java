package com.fahad.knowledge.domain.port.service;

import com.fahad.knowledge.application.dto.CategoryCommand;
import com.fahad.knowledge.domain.model.Category;

import java.util.List;

public interface CategoryService {
    Category create(CategoryCommand cmd);
    Category update(Long id, CategoryCommand cmd);
    Category getById(Long id);
    List<Category> getAll();
    void delete(Long id);
}
