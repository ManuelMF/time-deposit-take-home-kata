package org.ikigaidigital.infrastructure.web.mapper;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.model.Withdrawal;
import org.ikigaidigital.infrastructure.web.dto.TimeDepositResponse;
import org.ikigaidigital.infrastructure.web.dto.WithdrawalResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public final class TimeDepositWebMapper {
    private TimeDepositWebMapper() {
    }

    public static TimeDepositResponse toResponse(TimeDeposit deposit) {
        List<WithdrawalResponse> withdrawals = deposit.getWithdrawals().stream()
                .map(TimeDepositWebMapper::toWithdrawalResponse)
                .toList();

        BigDecimal balance = BigDecimal.valueOf(deposit.getBalance())
                .setScale(2, RoundingMode.HALF_UP);

        return new TimeDepositResponse(
                deposit.getId(),
                deposit.getPlanType(),
                balance,
                deposit.getOpenedDate(),
                deposit.getLastInterestAppliedDate(),
                withdrawals
        );
    }

    private static WithdrawalResponse toWithdrawalResponse(Withdrawal withdrawal) {
        return new WithdrawalResponse(
                withdrawal.getId(),
                BigDecimal.valueOf(withdrawal.getAmount()).setScale(2, RoundingMode.HALF_UP),
                withdrawal.getDate()
        );
    }
}
