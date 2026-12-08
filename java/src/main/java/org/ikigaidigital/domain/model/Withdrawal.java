package org.ikigaidigital.domain.model;

import java.time.LocalDate;

public final class Withdrawal {
    private final int id;
    private final int timeDepositId;
    private final Double amount;
    private final LocalDate date;

    public Withdrawal(int id, int timeDepositId, Double amount, LocalDate date) {
        this.id = id;
        this.timeDepositId = timeDepositId;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public int getTimeDepositId() {
        return timeDepositId;
    }

    public Double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
