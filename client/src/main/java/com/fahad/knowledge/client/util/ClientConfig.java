package com.fahad.knowledge.client.util;

public record ClientConfig(String baseUrl) {
    public static ClientConfig defaults() {
        String url = System.getProperty("api.baseUrl", "http://localhost:8080/api");
        return new ClientConfig(url);
    }
}
