package com.bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Abstract Account class - demonstrates Abstraction and Inheritance
 * 
 * This is the base class for all account types (Savings, Checking, Loan, etc.)
 * We use 'abstract' because we don't want anyone to create an Account directly -
 * they must create a specific type (SavingsAccount, CheckingAccount, etc.)
 */
public abstract class Account {
    protected final String accountId;
    protected final String customerId;
    protected BigDecimal balance;
    protected final AccountType accountType;
    protected List<Transaction> transactions;
    protected boolean isActive;
    public enum AccountType {
        SAVINGS, CHECKING, LOAN
    }

    // Constructor - initializes all fields
    public Account(String customerId, AccountType accountType, BigDecimal initialBalance) {
        this.accountId = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        this.isActive = true;
    }

    // Getters
    public String getAccountId() {
        return accountId;
    }
    public String getCustomerId() {
        return customerId;
    }
    public BigDecimal getBalance() {
        return balance;
    }
    public AccountType getAccountType() {
        return accountType;
    }
    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions); // Return a copy to protect internal state
    }
    public boolean isActive() {
        return isActive;
    }

    // Abstract methods - MUST be implemented by subclasses
    // Each account type will have different rules for these operations
    public abstract boolean withdraw(BigDecimal amount);
    public abstract boolean deposit(BigDecimal amount);
    public abstract BigDecimal calculateInterest();

    // Concrete methods - shared by all account types
    protected void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    public void deactivate() {
        isActive = false;
    }
    public void activate() {
        isActive = true;
    }
    public int getTransactionCount() {
        return transactions.size();
    }
    // toString() method
    @Override
    public String toString() {
        return "Account{" +
                "accountId='" + accountId + '\'' +
                ", accountType=" + accountType +
                ", balance=" + balance +
                ", isActive=" + isActive +
                ", transactionCount=" + transactions.size() +
                '}';
    }
}

