package org.ikigaidigital;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class TimeDepositCalculatorTest {
    private static final LocalDate AS_OF = LocalDate.of(2026, 12, 8);

    private TimeDeposit depositAtAge(String planType, double balance, int age) {
        return new TimeDeposit(1, planType, balance, AS_OF.minusDays(age));
    }

    @Test
    void basicAtAge30EarnsNoInterest() {
        TimeDeposit deposit = depositAtAge("basic", 1000.00, 30);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertNull(deposit.getLastInterestAppliedDate());
    }

    @Test
    void basicAtAge31EarnsOnePercentPerYearDividedByTwelve() {
        TimeDeposit deposit = depositAtAge("basic", 1000.00, 31);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.83), BigDecimal.valueOf(deposit.getBalance()));
        assertEquals(AS_OF, deposit.getLastInterestAppliedDate());
    }

    @Test
    void studentAtAge30EarnsNoInterest() {
        TimeDeposit deposit = depositAtAge("student", 1000.00, 30);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertNull(deposit.getLastInterestAppliedDate());
    }

    @Test
    void studentAtAge31EarnsThreePercentPerYearDividedByTwelve() {
        TimeDeposit deposit = depositAtAge("student", 1000.00, 31);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1002.50), BigDecimal.valueOf(deposit.getBalance()));
        assertEquals(AS_OF, deposit.getLastInterestAppliedDate());
    }

    @Test
    void studentAtAge365StillEarnsInterest() {
        TimeDeposit deposit = depositAtAge("student", 1000.00, 365);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1002.50), BigDecimal.valueOf(deposit.getBalance()));
        assertEquals(AS_OF, deposit.getLastInterestAppliedDate());
    }

    @Test
    void studentAtAge366EarnsNoInterest() {
        TimeDeposit deposit = depositAtAge("student", 1000.00, 366);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertNull(deposit.getLastInterestAppliedDate());
    }

    @Test
    void premiumAtAge45EarnsNoInterest() {
        TimeDeposit deposit = depositAtAge("premium", 1000.00, 45);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertNull(deposit.getLastInterestAppliedDate());
    }

    @Test
    void premiumAtAge46EarnsFivePercentPerYearDividedByTwelve() {
        TimeDeposit deposit = depositAtAge("premium", 1000.00, 46);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1004.17), BigDecimal.valueOf(deposit.getBalance()));
        assertEquals(AS_OF, deposit.getLastInterestAppliedDate());
    }

    @Test
    void unknownPlanTypeEarnsNoInterest() {
        TimeDeposit deposit = depositAtAge("unknown", 1000.00, 365);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertNull(deposit.getLastInterestAppliedDate());
    }

    @Test
    void halfUpRoundsPointZeroZeroFiveUp() {
        TimeDeposit premium = depositAtAge("premium", 1.20, 46);
        TimeDeposit basic = depositAtAge("basic", 6.00, 31);

        new TimeDepositCalculator().updateBalance(List.of(premium, basic), AS_OF);

        assertEquals(BigDecimal.valueOf(1.21), BigDecimal.valueOf(premium.getBalance()));
        assertEquals(BigDecimal.valueOf(6.01), BigDecimal.valueOf(basic.getBalance()));
        assertEquals(AS_OF, premium.getLastInterestAppliedDate());
        assertEquals(AS_OF, basic.getLastInterestAppliedDate());
    }

    @Test
    void zeroInterestLeavesExistingLastInterestAppliedDateUnchanged() {
        LocalDate previousDate = LocalDate.of(2025, 6, 30);
        TimeDeposit deposit = new TimeDeposit(1, "basic", 1000.00,
                AS_OF.minusDays(30), previousDate);

        new TimeDepositCalculator().updateBalance(List.of(deposit), AS_OF);

        assertEquals(BigDecimal.valueOf(1000.00), BigDecimal.valueOf(deposit.getBalance()));
        assertEquals(previousDate, deposit.getLastInterestAppliedDate());
    }
}
