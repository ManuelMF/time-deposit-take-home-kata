package org.ikigaidigital.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class TimeDeposit {
    private final int id;
    private final String planType;
    private Double balance;
    private final LocalDate openedDate;
    private LocalDate lastInterestAppliedDate;
    private final List<Withdrawal> withdrawals = new ArrayList<>();

    public TimeDeposit(int id, String planType, Double balance, LocalDate openedDate) {
        this(id, planType, balance, openedDate, null);
    }

    public TimeDeposit(int id, String planType, Double balance, LocalDate openedDate,
                       LocalDate lastInterestAppliedDate) {
        this.id = id;
        this.planType = planType;
        this.balance = balance;
        this.openedDate = openedDate;
        this.lastInterestAppliedDate = lastInterestAppliedDate;
    }

    public int getId() { return id; }

    public String getPlanType() { return planType; }

    public Double getBalance() { return balance; }

    public LocalDate getOpenedDate() { return openedDate; }

    public LocalDate getLastInterestAppliedDate() { return lastInterestAppliedDate; }

    public List<Withdrawal> getWithdrawals() { return List.copyOf(withdrawals); }

    public void setBalance(Double balance) { this.balance = balance; }

    public void setLastInterestAppliedDate(LocalDate lastInterestAppliedDate) {
        this.lastInterestAppliedDate = lastInterestAppliedDate;
    }

    public void setWithdrawals(List<Withdrawal> depositWithdrawals) {
        withdrawals.clear();
        withdrawals.addAll(depositWithdrawals);
    }
}
