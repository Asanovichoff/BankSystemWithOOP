package com.bank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * SavingsAccount - demonstrates Inheritance
 * Extends Account and implements savings-specific behavior
 */
public class SavingsAccount extends Account {
    // Constants for Savings Account rules
    private static final BigDecimal MINIMUM_BALANCE = new BigDecimal("100.00");
    private static final BigDecimal ANNUAL_INTEREST_RATE = new BigDecimal("0.02");

    // Constructor - must call super() to initialize parent class
    public SavingsAccount(String customerId, BigDecimal initialBalance) {
        super(customerId, Account.AccountType.SAVINGS, initialBalance);
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        // Check if account is active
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
        // Check if account is active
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
        // Calculate monthly interest: (balance * annual_rate) / 12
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
