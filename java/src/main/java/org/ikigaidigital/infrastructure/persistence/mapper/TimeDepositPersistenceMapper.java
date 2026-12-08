package org.ikigaidigital.infrastructure.persistence.mapper;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.infrastructure.persistence.entity.TimeDepositEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class TimeDepositPersistenceMapper {
    private TimeDepositPersistenceMapper() {
    }

    public static TimeDepositEntity toEntity(TimeDeposit deposit) {
        BigDecimal balance = BigDecimal.valueOf(deposit.getBalance()).setScale(2, RoundingMode.HALF_UP);
        return new TimeDepositEntity(
                deposit.getId(),
                deposit.getPlanType(),
                deposit.getOpenedDate(),
                deposit.getLastInterestAppliedDate(),
                balance
        );
    }

    public static TimeDeposit toDomain(TimeDepositEntity entity) {
        return new TimeDeposit(
                entity.getId(),
                entity.getPlanType(),
                entity.getBalance().doubleValue(),
                entity.getOpenedDate(),
                entity.getLastInterestAppliedDate()
        );
    }
}
