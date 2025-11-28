package com.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * CheckingAccount - demonstrates Inheritance and Polymorphism
 * Extends Account with checking account-specific behavior
 * 
 * Rules for Checking Accounts:
 * - No minimum balance (can go to $0)
 * - Allows overdraft up to a limit (e.g., -$500)
 * - No interest (0% interest rate)
 */
public class CheckingAccount extends Account {
    private static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal("500.00");

    // Constructor - must call super() with AccountType.CHECKING
    public CheckingAccount(String customerId, BigDecimal initialBalance) {
        super(customerId, Account.AccountType.CHECKING, initialBalance);
    }

    @Override
    public boolean withdraw(BigDecimal amount) {
        // 1. Check if account is active
        if(!isActive) return false;
        // 2. Validate amount > 0
        if(amount.compareTo(BigDecimal.ZERO)<=0) return false;
        // 3. Calculate new balance after withdrawal
        BigDecimal newBalance = balance.subtract(amount);
        // 4. Check if new balance >= -OVERDRAFT_LIMIT (allows negative up to limit)
        BigDecimal minimumAllowed = OVERDRAFT_LIMIT.negate(); // -$500
        if (newBalance.compareTo(minimumAllowed) < 0) {
            return false; // Would exceed overdraft limit
        }
        
        // 5. If valid: update balance, create Transaction, add to transactions, return true
        balance = newBalance;
        Transaction transaction = new Transaction(accountId, Transaction.TransactionType.WITHDRAWAL, amount, LocalDateTime.now());
        addTransaction(transaction);
        return true;
    }

    @Override
    public boolean deposit(BigDecimal amount) {
        // 1. Check if account is active
        if(!isActive) return false;
        // 2. Validate amount > 0
        if(amount.compareTo(BigDecimal.ZERO)<=0) return false;
        // 3. Update balance (remember BigDecimal is immutable!)
        balance = balance.add(amount);
        // 4. Create Transaction and add to transactions
        Transaction transaction = new Transaction(accountId, Transaction.TransactionType.DEPOSIT, amount, LocalDateTime.now());
        addTransaction(transaction);
        return true;
    }

    @Override
    public BigDecimal calculateInterest() {
        // Checking accounts don't earn interest
        return BigDecimal.ZERO;
    }

    public BigDecimal getOverdraftLimit() {
        return OVERDRAFT_LIMIT;
    }

    public boolean isOverdrawn() {
        // Account is overdrawn if balance is negative
        return balance.compareTo(BigDecimal.ZERO) < 0;
    }

    @Override
    public String toString() {
        return "CheckingAccount{" +
                "accountId='" + accountId + '\'' +
                ", balance=" + balance +
                ", overdraftLimit=" + OVERDRAFT_LIMIT +
                ", isOverdrawn=" + isOverdrawn() +
                ", transactionCount=" + getTransactionCount() +
                ", isActive=" + isActive +
                '}';
    }
}
