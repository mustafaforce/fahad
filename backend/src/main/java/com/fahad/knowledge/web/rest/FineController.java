package com.fahad.knowledge.web.rest;

import com.fahad.knowledge.application.mapper.FineMapper;
import com.fahad.knowledge.domain.port.service.FineService;
import com.fahad.knowledge.web.dto.FineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fines")
@RequiredArgsConstructor
public class FineController {

    private final FineService service;
    private final FineMapper mapper;

    @GetMapping("/by-member/{memberId}/unpaid")
    public List<FineResponse> unpaidForMember(@PathVariable Long memberId) {
        return service.listUnpaidForMember(memberId).stream().map(mapper::toResponse).toList();
    }

    @GetMapping("/by-member/{memberId}/total-unpaid")
    public Map<String, BigDecimal> totalUnpaid(@PathVariable Long memberId) {
        return Map.of("total", service.totalUnpaidForMember(memberId));
    }

    @PostMapping("/{fineId}/pay")
    @PreAuthorize("hasAnyRole('ADMIN','LIBRARIAN')")
    public FineResponse pay(@PathVariable Long fineId) {
        return mapper.toResponse(service.pay(fineId));
    }
}
