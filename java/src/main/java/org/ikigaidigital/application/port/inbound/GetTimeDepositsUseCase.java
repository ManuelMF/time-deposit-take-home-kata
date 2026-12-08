package org.ikigaidigital.application.port.inbound;

import org.ikigaidigital.domain.model.TimeDeposit;

import java.util.List;

public interface GetTimeDepositsUseCase {
    List<TimeDeposit> getAllTimeDeposits();
}
