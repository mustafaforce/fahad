package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.mapper.BookMapper;
import com.fahad.knowledge.domain.port.repository.BookSearchCriteria;
import com.fahad.knowledge.domain.port.repository.PageQuery;
import com.fahad.knowledge.domain.port.service.BookCatalogService;
import com.fahad.knowledge.web.dto.BookRequest;
import com.fahad.knowledge.web.dto.BookResponse;
import com.fahad.knowledge.web.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookCatalogService service;
    private final BookMapper mapper;

    @GetMapping
    public PageResponse<BookResponse> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "false") boolean onlyAvailable,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "true") boolean asc) {
        var criteria = new BookSearchCriteria(q, categoryId, onlyAvailable);
        var pageQuery = new PageQuery(page, size, sortBy, asc);
        return PageResponse.from(service.search(criteria, pageQuery), mapper::toResponse);
    }

    @GetMapping("/{id}")
    public BookResponse one(@PathVariable Long id) {
        return mapper.toResponse(service.getById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest req) {
        return ResponseEntity.ok(mapper.toResponse(service.create(req.toCommand())));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest req) {
        return mapper.toResponse(service.update(id, req.toCommand()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
