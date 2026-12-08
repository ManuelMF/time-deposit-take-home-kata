package org.ikigaidigital.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "timeDeposits")
public class TimeDepositEntity {
    @Id
    @Column(name = "id")
    private Integer id;

    @Column(name = "planType", nullable = false, length = 50)
    private String planType;

    @Column(name = "openedDate", nullable = false)
    private LocalDate openedDate;

    @Column(name = "lastInterestAppliedDate")
    private LocalDate lastInterestAppliedDate;

    @Column(name = "balance", nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    public TimeDepositEntity() {
    }

    public TimeDepositEntity(Integer id, String planType, LocalDate openedDate,
                             LocalDate lastInterestAppliedDate, BigDecimal balance) {
        this.id = id;
        this.planType = planType;
        this.openedDate = openedDate;
        this.lastInterestAppliedDate = lastInterestAppliedDate;
        this.balance = balance;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getPlanType() { return planType; }
    public void setPlanType(String planType) { this.planType = planType; }
    public LocalDate getOpenedDate() { return openedDate; }
    public void setOpenedDate(LocalDate openedDate) { this.openedDate = openedDate; }
    public LocalDate getLastInterestAppliedDate() { return lastInterestAppliedDate; }
    public void setLastInterestAppliedDate(LocalDate lastInterestAppliedDate) {
        this.lastInterestAppliedDate = lastInterestAppliedDate;
    }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
