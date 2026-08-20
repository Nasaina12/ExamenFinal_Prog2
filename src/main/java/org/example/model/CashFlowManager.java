package org.example.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CashFlowManager {
    private List<CashFlow> cashFlows;

    public CashFlowManager() {
        this.cashFlows = new ArrayList<>();
    }

    public void addCashFlow(CashFlow cashFlow) {
        cashFlows.add(cashFlow);
    }

    public List<CashFlow> getAllCashFlows() {
        return cashFlows;
    }

    public List<CashFlow> getCashFlowsByType(String type) {
        List<CashFlow> result = new ArrayList<>();
        for (CashFlow cf : cashFlows) {
            if (cf.getType().equals(type)) {
                result.add(cf);
            }
        }
        return result;
    }

    public List<CashFlow> getCashFlowsByUser(User user) {
        List<CashFlow> result = new ArrayList<>();
        for (CashFlow cf : cashFlows) {
            if (cf.getUser().getId().equals(user.getId())) {
                result.add(cf);
            }
        }
        return result;
    }

    public BigDecimal getBalance(User user) {
        BigDecimal balance = BigDecimal.ZERO;
        for (CashFlow cf : cashFlows) {
            if (cf.getUser().getId().equals(user.getId())) {
                if (cf instanceof Donation) {
                    balance = balance.add(cf.getAmount());
                } else if (cf instanceof Expense) {
                    balance = balance.subtract(cf.getAmount());
                }
            }
        }
        return balance;
    }
}