package com.fahad.knowledge.web.dto;

import com.fahad.knowledge.application.dto.CategoryCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(@NotBlank @Size(max = 64) String name, @Size(max = 255) String description) {
    public CategoryCommand toCommand() { return new CategoryCommand(name, description); }
}
