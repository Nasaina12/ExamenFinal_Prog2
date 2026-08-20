package org.example.servis;

import org.example.model.CashFlow;
import org.example.model.Donation;
import org.example.model.Expense;
import org.example.model.ExpenseFrequency;
import org.example.model.User;
import org.example.repository.CashFlowRepository;
import org.example.repository.UserRepository;
import java.math.BigDecimal;
import java.util.List;

public class CashFlowService {
    private CashFlowRepository cashFlowRepository;
    private UserRepository userRepository;

    public CashFlowService() {
        this.cashFlowRepository = new CashFlowRepository();
        this.userRepository = new UserRepository();
    }

    public void addDonation(String id, String userId, BigDecimal amount, String comment) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            Donation donation = new Donation(id, user, java.time.Instant.now(), amount, comment);
            cashFlowRepository.save(donation);
        }
    }

    public void addExpense(String id, String userId, BigDecimal amount,
                           String reason, ExpenseFrequency frequency) {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {
            Expense expense = new Expense(id, user, java.time.Instant.now(),
                    amount, reason, frequency);
            cashFlowRepository.save(expense);
        }
    }

    public List<CashFlow> getAllCashFlows() {
        return cashFlowRepository.findAll();
    }

    public List<CashFlow> getCashFlowsByType(String type) {
        return cashFlowRepository.findByType(type);
    }

    public List<CashFlow> getCashFlowsByUser(String userId) {
        return cashFlowRepository.findByUserId(userId);
    }

    public BigDecimal getBalance(String userId) {
        BigDecimal balance = BigDecimal.ZERO;
        List<CashFlow> userCashFlows = getCashFlowsByUser(userId);

        for (CashFlow cf : userCashFlows) {
            if (cf instanceof Donation) {
                balance = balance.add(cf.getAmount());
            } else if (cf instanceof Expense) {
                balance = balance.subtract(cf.getAmount());
            }
        }
        return balance;
    }

    public void addUser(User user) {
        userRepository.save(user);
    }
}