package com.fahad.knowledge.client.infrastructure.http;

import com.fahad.knowledge.client.domain.model.MemberDto;
import com.fahad.knowledge.client.domain.model.Page;
import com.fahad.knowledge.client.domain.port.MemberApi;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.LinkedHashMap;
import java.util.Map;

public class RestMemberApi implements MemberApi {
    private final RestClient http;
    public RestMemberApi(RestClient http) { this.http = http; }

    @Override
    public Page<MemberDto> search(String q, int page, int size) {
        Map<String, Object> params = new LinkedHashMap<>();
        if (q != null && !q.isBlank()) params.put("q", q);
        params.put("page", page);
        params.put("size", size);
        return http.get("/members" + RestClient.query(params), new TypeReference<Page<MemberDto>>() {});
    }

    @Override
    public MemberDto get(Long id) { return http.get("/members/" + id, MemberDto.class); }

    @Override
    public MemberDto create(Map<String, Object> payload) { return http.post("/members", payload, MemberDto.class); }

    @Override
    public MemberDto update(Long id, Map<String, Object> payload) {
        return http.put("/members/" + id, payload, MemberDto.class);
    }

    @Override
    public void suspend(Long id) { http.post("/members/" + id + "/suspend", null, Void.class); }

    @Override
    public void activate(Long id) { http.post("/members/" + id + "/activate", null, Void.class); }

    @Override
    public void delete(Long id) { http.delete("/members/" + id); }
}
