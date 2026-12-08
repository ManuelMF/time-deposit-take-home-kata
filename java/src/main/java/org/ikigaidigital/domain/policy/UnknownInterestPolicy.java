package org.ikigaidigital.domain.policy;

public final class UnknownInterestPolicy implements InterestPolicy {
    @Override
    public boolean supports(String planType) {
        return planType == null
                || !("basic".equals(planType)
                || "student".equals(planType)
                || "premium".equals(planType));
    }

    @Override
    public double calculateInterest(Double balance, long age) {
        return 0;
    }
}
