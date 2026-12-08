package org.ikigaidigital.infrastructure.persistence.repository;

import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.infrastructure.persistence.entity.TimeDepositEntity;
import org.ikigaidigital.infrastructure.persistence.mapper.TimeDepositPersistenceMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public final class JpaTimeDepositRepository implements TimeDepositRepository {
    private final SpringDataTimeDepositRepository springDataRepository;

    public JpaTimeDepositRepository(SpringDataTimeDepositRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public List<TimeDeposit> findAll() {
        return springDataRepository.findAll().stream()
                .map(TimeDepositPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void saveAll(List<TimeDeposit> deposits) {
        List<TimeDepositEntity> entities = deposits.stream()
                .map(TimeDepositPersistenceMapper::toEntity)
                .toList();
        springDataRepository.saveAll(entities);
    }
}
