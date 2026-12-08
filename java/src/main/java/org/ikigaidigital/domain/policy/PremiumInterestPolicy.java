package org.ikigaidigital.domain.policy;

public final class PremiumInterestPolicy implements InterestPolicy {
    @Override
    public boolean supports(String planType) {
        return "premium".equals(planType);
    }

    @Override
    public double calculateInterest(Double balance, long age) {
        if (age <= 45) {
            return 0;
        }
        return balance * 0.05 / 12;
    }
}
