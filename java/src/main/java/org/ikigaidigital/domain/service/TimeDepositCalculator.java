package org.ikigaidigital.domain.service;

import org.ikigaidigital.domain.model.TimeDeposit;
import org.ikigaidigital.domain.policy.BasicInterestPolicy;
import org.ikigaidigital.domain.policy.InterestPolicy;
import org.ikigaidigital.domain.policy.PremiumInterestPolicy;
import org.ikigaidigital.domain.policy.StudentInterestPolicy;
import org.ikigaidigital.domain.policy.UnknownInterestPolicy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public final class TimeDepositCalculator {
    private final List<InterestPolicy> policies;

    public TimeDepositCalculator() {
        this(List.of(
                new BasicInterestPolicy(),
                new StudentInterestPolicy(),
                new PremiumInterestPolicy(),
                new UnknownInterestPolicy()
        ));
    }

    public TimeDepositCalculator(List<InterestPolicy> policies) {
        this.policies = List.copyOf(policies);
    }

    public void updateBalance(List<TimeDeposit> deposits, LocalDate asOfDate) {
        for (TimeDeposit deposit : deposits) {
            long age = ChronoUnit.DAYS.between(deposit.getOpenedDate(), asOfDate);
            double interest = policies.stream()
                    .filter(policy -> policy.supports(deposit.getPlanType()))
                    .findFirst()
                    .map(policy -> policy.calculateInterest(deposit.getBalance(), age))
                    .orElse(0.0);

            double updatedBalance = deposit.getBalance()
                    + new BigDecimal(interest).setScale(2, RoundingMode.HALF_UP).doubleValue();
            deposit.setBalance(updatedBalance);

            if (interest > 0) {
                deposit.setLastInterestAppliedDate(asOfDate);
            }
        }
    }
}
