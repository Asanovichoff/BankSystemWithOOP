package com.bank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * SavingsAccount - demonstrates Inheritance
 * Extends Account and implements savings-specific behavior
 */
public class SavingsAccount extends Account {
    // TODO: Add constants for Savings Account rules:
    // - MINIMUM_BALANCE (e.g., $100) - Savings accounts must maintain this minimum
    // - ANNUAL_INTEREST_RATE (e.g., 0.02 for 2%)

    private static final BigDecimal MINIMUM_BALANCE = new BigDecimal("100.00");
    private static final BigDecimal ANNUAL_INTEREST_RATE = new BigDecimal("0.02");

    // Constructor - must call super() to initialize parent class
    public SavingsAccount(String customerId, BigDecimal initialBalance) {
        // TODO: Call super() with: customerId, AccountType.SAVINGS, initialBalance
        super(customerId, Account.AccountType.SAVINGS, initialBalance);
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        // TODO: Implement withdrawal logic:
        // 1. Check if account is active
        // 2. Validate amount > 0
        // 3. Check if balance after withdrawal >= MINIMUM_BALANCE
        // 4. If valid: update balance, create Transaction, add to transactions list, return true
        // 5. Otherwise: return false
        
        if (!isActive) {
            return false;
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        BigDecimal newBalance = balance.subtract(amount);
        if (newBalance.compareTo(MINIMUM_BALANCE) < 0) {
            return false; // Cannot go below minimum balance
        }
        
        balance = newBalance;
        Transaction transaction = new Transaction(accountId, Transaction.TransactionType.WITHDRAWAL, amount, LocalDateTime.now());
        addTransaction(transaction);
        return true;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        // TODO: Implement deposit logic:
        // 1. Check if account is active
        // 2. Validate amount > 0
        // 3. Update balance (remember BigDecimal is immutable!)
        // 4. Create Transaction and add to transactions
        // 5. Return true
        
        if (!isActive) {
            return false;
        }
        
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        
        balance = balance.add(amount); // IMPORTANT: BigDecimal is immutable!
        Transaction transaction = new Transaction(accountId, Transaction.TransactionType.DEPOSIT, amount, LocalDateTime.now());
        addTransaction(transaction);
        return true;
    }

    @Override
    public BigDecimal calculateInterest() {
        // TODO: Calculate monthly interest
        // Formula: (balance * annual_rate) / 12
        // Use divide() with RoundingMode.HALF_UP for precision
        
        BigDecimal monthlyInterest = balance.multiply(ANNUAL_INTEREST_RATE)
                .divide(new BigDecimal("12"), 4, RoundingMode.HALF_UP);
        return monthlyInterest;
    }

    // Getters for savings-specific constants
    public BigDecimal getMinimumBalance() {
        return MINIMUM_BALANCE;
    }

    @Override
    public String toString() {
        return "SavingsAccount{" +
                "accountId='" + accountId + '\'' +
                ", balance=" + balance +
                ", minimumBalance=" + MINIMUM_BALANCE +
                ", isActive=" + isActive +
                '}';
    }
}
