package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.util.ApiException;
import com.fahad.knowledge.client.util.ClientConfig;
import com.fahad.knowledge.client.util.TokenStore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class RestClient {

    private final HttpClient http;
    private final ObjectMapper json;
    private final ClientConfig config;
    private final TokenStore tokens;

    public RestClient(ClientConfig config, TokenStore tokens) {
        this.config = config;
        this.tokens = tokens;
        this.http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
        this.json = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .findAndRegisterModules();
    }

    public ObjectMapper json() { return json; }

    public <T> T get(String path, TypeReference<T> type) { return send("GET", path, null, type); }
    public <T> T get(String path, Class<T> cls) { return send("GET", path, null, new TypeReference<T>() {
        @Override public java.lang.reflect.Type getType() { return cls; }
    }); }

    public <T> T post(String path, Object body, Class<T> cls) {
        return send("POST", path, body, new TypeReference<T>() {
            @Override public java.lang.reflect.Type getType() { return cls; }
        });
    }
    public <T> T post(String path, Object body, TypeReference<T> type) { return send("POST", path, body, type); }

    public <T> T put(String path, Object body, Class<T> cls) {
        return send("PUT", path, body, new TypeReference<T>() {
            @Override public java.lang.reflect.Type getType() { return cls; }
        });
    }

    public void delete(String path) { send("DELETE", path, null, null); }

    public static String query(Map<String, Object> params) {
        if (params == null || params.isEmpty()) return "";
        Map<String, Object> ordered = new LinkedHashMap<>(params);
        String s = ordered.entrySet().stream()
                .filter(e -> e.getValue() != null)
                .map(e -> URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8) + "=" +
                        URLEncoder.encode(e.getValue().toString(), StandardCharsets.UTF_8))
                .collect(Collectors.joining("&"));
        return s.isEmpty() ? "" : "?" + s;
    }

    @SuppressWarnings("unchecked")
    private <T> T send(String method, String path, Object body, TypeReference<T> type) {
        try {
            URI uri = URI.create(config.baseUrl() + path);
            HttpRequest.Builder b = HttpRequest.newBuilder(uri)
                    .timeout(Duration.ofSeconds(30))
                    .header("Accept", "application/json");
            if (tokens.token() != null) b.header("Authorization", "Bearer " + tokens.token());

            if (body == null) {
                b.method(method, BodyPublishers.noBody());
            } else {
                b.header("Content-Type", "application/json");
                b.method(method, BodyPublishers.ofString(json.writeValueAsString(body)));
            }

            HttpResponse<String> resp = http.send(b.build(), BodyHandlers.ofString());
            int status = resp.statusCode();
            String responseBody = resp.body();

            if (status >= 400) {
                String msg = "HTTP " + status;
                try {
                    JsonNode node = json.readTree(responseBody);
                    if (node.has("message")) msg = node.get("message").asText();
                } catch (Exception ignored) {
                    if (responseBody != null && !responseBody.isBlank()) msg = responseBody;
                }
                throw new ApiException(status, msg);
            }
            if (type == null || responseBody == null || responseBody.isBlank()) return null;
            return (T) json.readValue(responseBody, json.getTypeFactory().constructType(type.getType()));
        } catch (ApiException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiException(0, "Network error: " + e.getMessage());
        }
    }
}
