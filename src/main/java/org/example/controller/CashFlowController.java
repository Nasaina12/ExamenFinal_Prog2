package org.example.controller;

import org.example.model.ExpenseFrequency;
import org.example.model.CashFlow;
import org.example.model.User;
import org.example.servis.CashFlowService;
import java.math.BigDecimal;
import java.util.List;

public class CashFlowController {
    private CashFlowService cashFlowService;

    public CashFlowController() {
        this.cashFlowService = new CashFlowService();
    }

    public void getAllCashFlows() {
        System.out.println("=== TOUS LES CASHFLOWS ===");
        List<CashFlow> cashFlows = cashFlowService.getAllCashFlows();
        for (CashFlow cf : cashFlows) {
            System.out.println(cf);
        }
    }

    public void getCashFlowsByType(String type) {
        System.out.println("=== " + type + "S ===");
        List<CashFlow> cashFlows = cashFlowService.getCashFlowsByType(type);
        for (CashFlow cf : cashFlows) {
            System.out.println(cf);
        }
    }

    public void getCashFlowsByUser(String userId) {
        System.out.println("=== CASHFLOWS USER " + userId + " ===");
        List<CashFlow> cashFlows = cashFlowService.getCashFlowsByUser(userId);
        for (CashFlow cf : cashFlows) {
            System.out.println(cf);
        }
    }

    public void getBalance(String userId) {
        BigDecimal balance = cashFlowService.getBalance(userId);
        System.out.println("Solde user " + userId + ": " + balance + " €");
    }

    public void createDonation(String id, String userId, String amount, String comment) {
        cashFlowService.addDonation(id, userId, new BigDecimal(amount), comment);
        System.out.println("Donation créée: " + id);
    }

    public void createExpense(String id, String userId, String amount,
                              String reason, ExpenseFrequency frequency) {
        cashFlowService.addExpense(id, userId, new BigDecimal(amount), reason, frequency);
        System.out.println("Dépense créée: " + id);
    }

    public void createUser(String id, String firstName, String lastName,
                           String email, String phone) {
        User user = new User(id, firstName, lastName, email, phone);
        cashFlowService.addUser(user);
        System.out.println("User créé: " + id);
    }
}