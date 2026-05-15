package com.fahad.knowledge.client.domain.model;

import java.util.List;

public record Page<T>(List<T> content, int page, int size, long totalElements, int totalPages) {}
