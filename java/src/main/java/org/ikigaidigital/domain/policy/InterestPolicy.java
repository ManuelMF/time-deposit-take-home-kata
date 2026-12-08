package org.ikigaidigital.domain.policy;

/**
 * Calculates the interest applicable to a plan for a given balance and age.
 * Implementations do not mutate domain state.
 */
public interface InterestPolicy {
    boolean supports(String planType);

    double calculateInterest(Double balance, long age);
}
