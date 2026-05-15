package com.fahad.knowledge.application.mapper;

import com.fahad.knowledge.domain.model.Category;
import com.fahad.knowledge.web.dto.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    public CategoryResponse toResponse(Category c) {
        return new CategoryResponse(c.getId(), c.getName(), c.getDescription());
    }
}
