package org.ikigaidigital.domain.policy;

public final class BasicInterestPolicy implements InterestPolicy {
    @Override
    public boolean supports(String planType) {
        return "basic".equals(planType);
    }

    @Override
    public double calculateInterest(Double balance, long age) {
        if (age <= 30) {
            return 0;
        }
        return balance * 0.01 / 12;
    }
}
