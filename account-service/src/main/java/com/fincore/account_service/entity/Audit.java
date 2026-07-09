package com.fincore.account_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
public class Audit {

    @Id
    @GeneratedValue
    private UUID auditId;

    private String action;

    private LocalDateTime timestamp;

    // Constructors
    public Audit() {}

    public Audit(String action) {
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and Setters
    public UUID getAuditId() {
        return auditId;
    }

    public void setAuditId(UUID auditId) {
        this.auditId = auditId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}