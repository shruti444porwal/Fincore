package com.fincore.account_service.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue
    private UUID txnId;

    private UUID accId;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private BigDecimal amount;

    // Constructors
    public Transaction() {}

    public Transaction(UUID accId, TransactionType type, BigDecimal amount) {
        this.accId = accId;
        this.type = type;
        this.amount = amount;
    }

    // Getters and Setters
    public UUID getTxnId() {
        return txnId;
    }

    public void setTxnId(UUID txnId) {
        this.txnId = txnId;
    }

    public UUID getAccId() {
        return accId;
    }

    public void setAccId(UUID accId) {
        this.accId = accId;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}