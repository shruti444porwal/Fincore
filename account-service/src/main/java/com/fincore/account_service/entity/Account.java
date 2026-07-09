package com.fincore.account_service.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class Account implements Serializable {

    @Id
    @GeneratedValue
    private UUID accId;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    private AccountStatus status = AccountStatus.OPEN;

    // Constructors
    public Account() {}

    public Account(AccountType type, BigDecimal balance) {
        this.type = type;
        this.balance = balance;
        this.status = AccountStatus.OPEN;
    }

    // Getters and Setters
    public UUID getAccId() {
        return accId;
    }

    public void setAccId(UUID accId) {
        this.accId = accId;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }
}