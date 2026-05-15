package com.fahad.knowledge.infrastructure.persistence.adapter;

import com.fahad.knowledge.domain.model.Category;
import com.fahad.knowledge.domain.port.repository.CategoryRepository;
import com.fahad.knowledge.infrastructure.persistence.jpa.SpringDataCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CategoryRepositoryAdapter implements CategoryRepository {

    private final SpringDataCategoryRepository jpa;

    @Override public Category save(Category c) { return jpa.save(c); }
    @Override public Optional<Category> findById(Long id) { return jpa.findById(id); }
    @Override public Optional<Category> findByName(String name) { return jpa.findByName(name); }
    @Override public boolean existsByName(String name) { return jpa.existsByName(name); }
    @Override public List<Category> findAll() { return jpa.findAll(); }
    @Override public void deleteById(Long id) { jpa.deleteById(id); }
}
