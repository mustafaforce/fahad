package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.mapper.ReservationMapper;
import com.fahad.knowledge.domain.port.service.ReservationService;
import com.fahad.knowledge.web.dto.ReservationRequest;
import com.fahad.knowledge.web.dto.ReservationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService service;
    private final ReservationMapper mapper;

    @PostMapping
    public ResponseEntity<ReservationResponse> reserve(@Valid @RequestBody ReservationRequest req) {
        return ResponseEntity.ok(mapper.toResponse(service.reserve(req.bookId(), req.memberId())));
    }

    @PostMapping("/{id}/cancel")
    public ReservationResponse cancel(@PathVariable Long id) {
        return mapper.toResponse(service.cancel(id));
    }

    @GetMapping("/by-member/{memberId}")
    public List<ReservationResponse> byMember(@PathVariable Long memberId) {
        return service.listForMember(memberId).stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/by-book/{bookId}")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public List<ReservationResponse> byBook(@PathVariable Long bookId) {
        return service.listPendingForBook(bookId).stream().map(mapper::toResponse).toList();
    }
}
