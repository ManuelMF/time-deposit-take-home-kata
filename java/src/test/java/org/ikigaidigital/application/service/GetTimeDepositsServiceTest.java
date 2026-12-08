package org.ikigaidigital.application.service;

import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.application.port.outbound.WithdrawalRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.model.Withdrawal;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GetTimeDepositsServiceTest {
    @Test
    void attachesWithdrawalsToEveryDeposit() {
        TimeDepositRepository timeDepositRepository = mock(TimeDepositRepository.class);
        WithdrawalRepository withdrawalRepository = mock(WithdrawalRepository.class);
        TimeDeposit deposit = new TimeDeposit(
                1, "basic", 1000.00, LocalDate.of(2025, 1, 1));
        Withdrawal withdrawal = new Withdrawal(
                10, 1, 100.00, LocalDate.of(2026, 1, 1));

        when(timeDepositRepository.findAll()).thenReturn(List.of(deposit));
        when(withdrawalRepository.findByTimeDepositId(1)).thenReturn(List.of(withdrawal));

        GetTimeDepositsService service = new GetTimeDepositsService(
                timeDepositRepository, withdrawalRepository);

        List<TimeDeposit> result = service.getAllTimeDeposits();

        assertEquals(1, result.size());
        assertEquals(1, result.get(0).getWithdrawals().size());
        assertEquals(10, result.get(0).getWithdrawals().get(0).getId());
        verify(withdrawalRepository).findByTimeDepositId(1);
    }
}
