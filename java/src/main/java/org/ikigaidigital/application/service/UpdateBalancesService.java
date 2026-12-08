package org.ikigaidigital.application.service;

import org.ikigaidigital.application.port.inbound.UpdateBalancesUseCase;
import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.service.TimeDepositCalculator;

import java.time.LocalDate;
import java.util.List;

public final class UpdateBalancesService implements UpdateBalancesUseCase {
    private final TimeDepositRepository timeDepositRepository;
    private final TimeDepositCalculator calculator;

    public UpdateBalancesService(TimeDepositRepository timeDepositRepository,
                                 TimeDepositCalculator calculator) {
        this.timeDepositRepository = timeDepositRepository;
        this.calculator = calculator;
    }

    @Override
    public void updateBalances(LocalDate asOfDate) {
        List<TimeDeposit> deposits = timeDepositRepository.findAll();
        calculator.updateBalance(deposits, asOfDate);
        timeDepositRepository.saveAll(deposits);
    }
}
