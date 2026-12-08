package org.ikigaidigital.application.port.inbound;

import java.time.LocalDate;

public interface UpdateBalancesUseCase {
    void updateBalances(LocalDate asOfDate);
}
