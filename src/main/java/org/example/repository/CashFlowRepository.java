package org.example.repository;

import org.example.model.CashFlow;

import java.util.ArrayList;
import java.util.List;

public class CashFlowRepository {
    private final List<CashFlow> cashFlows = new ArrayList<>();

    public void save(CashFlow cashFlow) {
        for (int index = 0; index < cashFlows.size(); index++) {
            if (cashFlows.get(index).getId().equals(cashFlow.getId())) {
                cashFlows.set(index, cashFlow);
                return;
            }
        }
        cashFlows.add(cashFlow);
    }

    public List<CashFlow> findAll() {
        return new ArrayList<>(cashFlows);
    }

    public List<CashFlow> findByType(String type) {
        List<CashFlow> result = new ArrayList<>();
        for (CashFlow cashFlow : cashFlows) {
            if (cashFlow.getType().equals(type)) {
                result.add(cashFlow);
            }
        }
        return result;
    }

    public List<CashFlow> findByUserId(String userId) {
        List<CashFlow> result = new ArrayList<>();
        for (CashFlow cashFlow : cashFlows) {
            if (cashFlow.getUser().getId().equals(userId)) {
                result.add(cashFlow);
            }
        }
        return result;
    }
}
