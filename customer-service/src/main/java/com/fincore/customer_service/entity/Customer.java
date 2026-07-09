package com.fincore.customer_service.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue
    private UUID custId;

    private String name;

    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;

    // Constructors
    public Customer() {}

    public Customer(String name, KycStatus kycStatus) {
        this.name = name;
        this.kycStatus = kycStatus;
    }

    // Getters and Setters
    public UUID getCustId() {
        return custId;
    }

    public void setCustId(UUID custId) {
        this.custId = custId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public KycStatus getKycStatus() {
        return kycStatus;
    }

    public void setKycStatus(KycStatus kycStatus) {
        this.kycStatus = kycStatus;
    }
}