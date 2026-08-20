package org.example.model;

import java.math.BigDecimal;
import java.time.Instant;

public abstract class CashFlow {
    private String id;
    private User user;
    private Instant createdAt;
    private BigDecimal amount;

    public CashFlow(String id, User user, Instant createdAt, BigDecimal amount) {
        this.id = id;
        this.user = user;
        this.createdAt = createdAt;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "CashFlow{" +
                "id='" + id + '\'' +
                ", user=" + user.getFirstName() + " " + user.getLastName() +
                ", createdAt=" + createdAt +
                ", amount=" + amount +
                '}';
    }
}
