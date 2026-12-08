package org.ikigaidigital.infrastructure.persistence.repository;

import org.ikigaidigital.infrastructure.persistence.entity.WithdrawalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataWithdrawalRepository
        extends JpaRepository<WithdrawalEntity, Integer> {
    List<WithdrawalEntity> findByTimeDepositIdOrderByIdAsc(Integer timeDepositId);
}
