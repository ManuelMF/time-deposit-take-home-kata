package org.ikigaidigital.domain.policy;

public final class StudentInterestPolicy implements InterestPolicy {
    @Override
    public boolean supports(String planType) {
        return "student".equals(planType);
    }

    @Override
    public double calculateInterest(Double balance, long age) {
        if (age <= 30 || age >= 366) {
            return 0;
        }
        return balance * 0.03 / 12;
    }
}
