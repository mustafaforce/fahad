package com.fahad.knowledge.domain.port.repository;

import com.fahad.knowledge.domain.model.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findById(Long id);
    Optional<Category> findByName(String name);
    boolean existsByName(String name);
    List<Category> findAll();
    void deleteById(Long id);
}
