package com.fahad.knowledge.client.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CategoryDto(Long id, String name, String description) {
    @Override public String toString() { return name; }
}
