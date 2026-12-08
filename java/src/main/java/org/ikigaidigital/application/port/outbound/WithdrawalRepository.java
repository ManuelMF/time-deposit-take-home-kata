package org.ikigaidigital.application.port.outbound;

import org.ikigaidigital.domain.model.Withdrawal;

import java.util.List;

public interface WithdrawalRepository {
    List<Withdrawal> findAll();

    List<Withdrawal> findByTimeDepositId(int timeDepositId);
}
