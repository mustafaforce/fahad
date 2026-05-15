package com.fahad.knowledge.web.dto;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(Instant timestamp, int status, String error, String message, String path, List<FieldError> fieldErrors) {
    public record FieldError(String field, String message) {}
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(Instant.now(), status, error, message, path, List.of());
    }
    public static ErrorResponse withFields(int status, String error, String message, String path, List<FieldError> fields) {
        return new ErrorResponse(Instant.now(), status, error, message, path, fields);
    }
}
