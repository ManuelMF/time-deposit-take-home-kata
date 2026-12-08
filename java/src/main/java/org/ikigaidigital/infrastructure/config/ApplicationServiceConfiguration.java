package org.ikigaidigital.infrastructure.config;

import org.ikigaidigital.application.port.inbound.GetTimeDepositsUseCase;
import org.ikigaidigital.application.port.inbound.UpdateBalancesUseCase;
import org.ikigaidigital.application.port.outbound.TimeDepositRepository;
import org.ikigaidigital.application.port.outbound.WithdrawalRepository;
import org.ikigaidigital.application.service.GetTimeDepositsService;
import org.ikigaidigital.application.service.UpdateBalancesService;
import org.ikigaidigital.domain.service.TimeDepositCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationServiceConfiguration {
    @Bean
    public GetTimeDepositsUseCase getTimeDepositsUseCase(
            TimeDepositRepository timeDepositRepository,
            WithdrawalRepository withdrawalRepository) {
        return new GetTimeDepositsService(timeDepositRepository, withdrawalRepository);
    }

    @Bean
    public UpdateBalancesUseCase updateBalancesUseCase(
            TimeDepositRepository timeDepositRepository,
            TimeDepositCalculator calculator) {
        return new UpdateBalancesService(timeDepositRepository, calculator);
    }
}
