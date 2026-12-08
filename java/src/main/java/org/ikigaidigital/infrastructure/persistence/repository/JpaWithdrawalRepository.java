package org.ikigaidigital.infrastructure.persistence.repository;

import org.ikigaidigital.application.port.outbound.WithdrawalRepository;
import org.ikigaidigital.domain.model.Withdrawal;
import org.ikigaidigital.infrastructure.persistence.mapper.WithdrawalPersistenceMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public final class JpaWithdrawalRepository implements WithdrawalRepository {
    private final SpringDataWithdrawalRepository springDataRepository;

    public JpaWithdrawalRepository(SpringDataWithdrawalRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public List<Withdrawal> findAll() {
        return springDataRepository.findAll().stream()
                .map(WithdrawalPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Withdrawal> findByTimeDepositId(int timeDepositId) {
        return springDataRepository.findByTimeDepositIdOrderByIdAsc(timeDepositId).stream()
                .map(WithdrawalPersistenceMapper::toDomain)
                .toList();
    }
}
