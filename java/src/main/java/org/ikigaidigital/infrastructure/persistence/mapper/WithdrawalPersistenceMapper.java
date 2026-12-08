package org.ikigaidigital.infrastructure.persistence.mapper;

import org.ikigaidigital.domain.model.Withdrawal;
import org.ikigaidigital.infrastructure.persistence.entity.WithdrawalEntity;

public final class WithdrawalPersistenceMapper {
    private WithdrawalPersistenceMapper() {
    }

    public static WithdrawalEntity toEntity(Withdrawal withdrawal) {
        return new WithdrawalEntity(
                withdrawal.getId(),
                withdrawal.getTimeDepositId(),
                java.math.BigDecimal.valueOf(withdrawal.getAmount()),
                withdrawal.getDate()
        );
    }

    public static Withdrawal toDomain(WithdrawalEntity entity) {
        return new Withdrawal(
                entity.getId(),
                entity.getTimeDepositId(),
                entity.getAmount().doubleValue(),
                entity.getDate()
        );
    }
}
