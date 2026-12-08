package org.ikigaidigital.domain.policy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InterestPolicyTest {
    @Test
    void basicPolicyUsesItsPlanBoundary() {
        BasicInterestPolicy policy = new BasicInterestPolicy();

        assertTrue(policy.supports("basic"));
        assertFalse(policy.supports("student"));
        assertEquals(0.0, policy.calculateInterest(1000.00, 30));
        assertEquals(0.8333333333333334, policy.calculateInterest(1000.00, 31), 0.000001);
    }

    @Test
    void studentPolicyUsesItsLowerAndUpperBoundaries() {
        StudentInterestPolicy policy = new StudentInterestPolicy();

        assertEquals(0.0, policy.calculateInterest(1000.00, 30));
        assertEquals(2.50, policy.calculateInterest(1000.00, 31));
        assertEquals(2.50, policy.calculateInterest(1000.00, 365));
        assertEquals(0.0, policy.calculateInterest(1000.00, 366));
    }

    @Test
    void premiumPolicyUsesItsPlanBoundary() {
        PremiumInterestPolicy policy = new PremiumInterestPolicy();

        assertEquals(0.0, policy.calculateInterest(1000.00, 45));
        assertEquals(4.166666666666667, policy.calculateInterest(1000.00, 46), 0.000001);
    }

    @Test
    void unknownPolicySupportsUnknownAndNullPlans() {
        UnknownInterestPolicy policy = new UnknownInterestPolicy();

        assertTrue(policy.supports("corporate"));
        assertTrue(policy.supports(null));
        assertFalse(policy.supports("basic"));
        assertEquals(0.0, policy.calculateInterest(1000.00, 365));
    }
}
