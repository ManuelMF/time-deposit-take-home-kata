package org.ikigaidigital.application.port.outbound;

import org.ikigaidigital.domain.model.TimeDeposit;

import java.util.List;

public interface TimeDepositRepository {
    List<TimeDeposit> findAll();

    void saveAll(List<TimeDeposit> deposits);
}
