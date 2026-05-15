package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.application.dto.CategoryCommand;
import com.fahad.knowledge.domain.exception.DuplicateResourceException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Category;
import com.fahad.knowledge.domain.port.repository.CategoryRepository;
import com.fahad.knowledge.domain.port.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;

    @Override
    @Transactional
    public Category create(CategoryCommand cmd) {
        if (repo.existsByName(cmd.name())) {
            throw new DuplicateResourceException("Category name already exists: " + cmd.name());
        }
        return repo.save(Category.builder().name(cmd.name()).description(cmd.description()).build());
    }

    @Override
    @Transactional
    public Category update(Long id, CategoryCommand cmd) {
        Category c = getById(id);
        if (!c.getName().equals(cmd.name()) && repo.existsByName(cmd.name())) {
            throw new DuplicateResourceException("Category name already exists: " + cmd.name());
        }
        c.setName(cmd.name());
        c.setDescription(cmd.description());
        return repo.save(c);
    }

    @Override
    @Transactional(readOnly = true)
    public Category getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAll() { return repo.findAll(); }

    @Override
    @Transactional
    public void delete(Long id) {
        if (repo.findById(id).isEmpty()) throw new ResourceNotFoundException("Category", id);
        repo.deleteById(id);
    }
}
