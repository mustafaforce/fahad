package com.fahad.knowledge.domain.exception;

public class ResourceNotFoundException extends DomainException {
    public ResourceNotFoundException(String entity, Object id) {
        super("%s not found: %s".formatted(entity, id));
    }
    public ResourceNotFoundException(String message) { super(message); }
}
