package com.fahad.knowledge.application.usecase;

import com.fahad.knowledge.domain.exception.BusinessRuleException;
import com.fahad.knowledge.domain.exception.ResourceNotFoundException;
import com.fahad.knowledge.domain.model.Fine;
import com.fahad.knowledge.domain.model.Loan;
import com.fahad.knowledge.domain.port.repository.FineRepository;
import com.fahad.knowledge.domain.port.service.FineService;
import com.fahad.knowledge.infrastructure.config.LibraryProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FineServiceImpl implements FineService {

    private final FineRepository fineRepo;
    private final LibraryProperties props;

    @Override
    @Transactional
    public Optional<Fine> calculateForReturn(Loan loan) {
        if (loan.getReturnedAt() == null) {
            throw new BusinessRuleException("Loan not yet returned");
        }
        LocalDate returnDate = loan.getReturnedAt().atZone(ZoneId.systemDefault()).toLocalDate();
        long daysLate = ChronoUnit.DAYS.between(loan.getDueDate(), returnDate);
        if (daysLate <= 0) return Optional.empty();

        BigDecimal amount = props.finePerDay().multiply(BigDecimal.valueOf(daysLate));
        Fine fine = Fine.builder()
                .loan(loan)
                .member(loan.getMember())
                .amount(amount)
                .paid(false)
                .build();
        return Optional.of(fineRepo.save(fine));
    }

    @Override
    @Transactional
    public Fine pay(Long fineId) {
        Fine f = fineRepo.findById(fineId)
                .orElseThrow(() -> new ResourceNotFoundException("Fine", fineId));
        if (f.isPaid()) throw new BusinessRuleException("Fine already paid");
        f.setPaid(true);
        f.setPaidAt(Instant.now());
        return fineRepo.save(f);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Fine> listUnpaidForMember(Long memberId) {
        return fineRepo.findByMemberIdAndPaid(memberId, false);
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal totalUnpaidForMember(Long memberId) {
        return fineRepo.sumUnpaidByMemberId(memberId);
    }
}
