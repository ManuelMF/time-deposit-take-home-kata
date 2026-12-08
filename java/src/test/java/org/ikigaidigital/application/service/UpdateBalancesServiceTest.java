package org.ikigaidigital.application.service;

import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.service.TimeDepositCalculator;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UpdateBalancesServiceTest {
    @Test
    void updatesAndSavesAllDepositsAtTheRequestedDate() {
        TimeDepositRepository repository = mock(TimeDepositRepository.class);
        TimeDeposit deposit = new TimeDeposit(
                1, "basic", 1000.00, LocalDate.of(2025, 1, 1));
        when(repository.findAll()).thenReturn(List.of(deposit));

        UpdateBalancesService service = new UpdateBalancesService(
                repository, new TimeDepositCalculator());
        LocalDate asOfDate = LocalDate.of(2026, 12, 8);

        service.updateBalances(asOfDate);

        assertEquals(1000.83, deposit.getBalance());
        assertEquals(asOfDate, deposit.getLastInterestAppliedDate());
        verify(repository).saveAll(List.of(deposit));
    }
}
