package org.example.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Donation extends CashFlow {
    private String comment;

    public Donation(String id, User user, Instant createdAt,
                    BigDecimal amount, String comment) {
        super(id, user, createdAt, amount);
        this.comment = comment;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String getType() {
        return "DONATION";
    }

    @Override
    public String toString() {
        return "Donation{" +
                "comment='" + comment + '\'' +
                ", id='" + getId() + '\'' +
                ", amount=" + getAmount() +
                '}';
    }
}