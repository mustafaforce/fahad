package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.mapper.MemberMapper;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.MemberService;
import com.fahad.knowledge.web.dto.MemberRequest;
import com.fahad.knowledge.web.dto.MemberResponse;
import com.fahad.knowledge.web.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
public class MemberController {

    private final MemberService service;
    private final MemberMapper mapper;

    @GetMapping
    public PageResponse<MemberResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "fullName") String sortBy,
            @RequestParam(defaultValue = "true") boolean asc) {
        return PageResponse.from(service.search(q, new PageQuery(page, size, sortBy, asc)), mapper::toResponse);
    }

    @GetMapping("/{id}")
    public MemberResponse one(@PathVariable Long id) { return mapper.toResponse(service.getById(id)); }

    @PostMapping
    public ResponseEntity<MemberResponse> create(@Valid @RequestBody MemberRequest req) {
        return ResponseEntity.ok(mapper.toResponse(service.create(req.toCommand())));
    }

    @PutMapping("/{id}")
    public MemberResponse update(@PathVariable Long id, @Valid @RequestBody MemberRequest req) {
        return mapper.toResponse(service.update(id, req.toCommand()));
    }

    @PostMapping("/{id}/suspend")
    public ResponseEntity<Void> suspend(@PathVariable Long id) {
        service.suspend(id); return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        service.activate(id); return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
