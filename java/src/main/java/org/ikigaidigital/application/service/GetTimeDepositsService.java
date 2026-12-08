package org.ikigaidigital.application.service;

import org.ikigaidigital.application.port.inbound.GetTimeDepositsUseCase;
import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.application.port.outbound.WithdrawalRepository;
import org.ikigaidigital.domain.model.TimeDeposit;

import java.util.List;

public final class GetTimeDepositsService implements GetTimeDepositsUseCase {
    private final TimeDepositRepository timeDepositRepository;
    private final WithdrawalRepository withdrawalRepository;

    public GetTimeDepositsService(TimeDepositRepository timeDepositRepository,
                                  WithdrawalRepository withdrawalRepository) {
        this.timeDepositRepository = timeDepositRepository;
        this.withdrawalRepository = withdrawalRepository;
    }

    @Override
    public List<TimeDeposit> getAllTimeDeposits() {
        List<TimeDeposit> deposits = timeDepositRepository.findAll();

        for (TimeDeposit deposit : deposits) {
            deposit.setWithdrawals(
                    withdrawalRepository.findByTimeDepositId(deposit.getId())
            );
        }

        return deposits;
    }
}
