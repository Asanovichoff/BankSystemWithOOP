package com.bank.service;

import com.bank.model.Account;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * AccountService - Service layer for account operations
 * Demonstrates Service Layer pattern and business logic encapsulation
 * 
 * This class handles:
 * - Creating accounts
 * - Deposits and withdrawals
 * - Transfers between accounts
 * - Account lookups
 * 
 * Note: For now, we'll use in-memory storage (HashMap)
 * Later, we'll move to a proper Repository pattern
 */
public class AccountService {
    // In-memory storage for accounts (key: accountId, value: Account)
    private Map<String, Account> accounts;
    
    // Constructor
    public AccountService() {
        this.accounts = new HashMap<>();
    }

    /**
     * Create a new Savings Account
     * @param customerId The customer who owns this account
     * @param initialBalance Starting balance (must be >= $100 for savings)
     * @return The created SavingsAccount, or null if creation failed
     */
    public SavingsAccount createSavingsAccount(String customerId, BigDecimal initialBalance) {
        // 1. Validate initialBalance >= $100 (savings minimum)
        BigDecimal minimumBalance = new BigDecimal("100.00");
        if (initialBalance.compareTo(minimumBalance) < 0) {
            return null;
        }
        // 2. Create new SavingsAccount instance
        SavingsAccount savingsAccount = new SavingsAccount(customerId, initialBalance);
        // 3. Store it in the accounts Map using accountId as key
        accounts.put(savingsAccount.getAccountId(), savingsAccount);
        // 4. Return the created account
        return savingsAccount;
    }

    /**
     * Create a new Checking Account
     * @param customerId The customer who owns this account
     * @param initialBalance Starting balance
     * @return The created CheckingAccount
     */
    public CheckingAccount createCheckingAccount(String customerId, BigDecimal initialBalance) {
        // 1. Create new CheckingAccount instance
        CheckingAccount checkingAccount = new CheckingAccount(customerId, initialBalance);
        // 2. Store it in the accounts Map using accountId as key
        accounts.put(checkingAccount.getAccountId(), checkingAccount);
        // 3. Return the created account
        return checkingAccount;
    }

    /**
     * Deposit money into an account
     * @param accountId The account to deposit into
     * @param amount The amount to deposit
     * @return true if deposit was successful, false otherwise
     */
    public boolean deposit(String accountId, BigDecimal amount) {
        // 1. Find the account by accountId from the Map
        Account account = accounts.get(accountId);
        // 2. Check if account exists (return false if not found)
        if (account == null) {
            return false;
        }
        // 3. Call account.deposit(amount) - returns boolean
        return account.deposit(amount);
    }

    /**
     * Withdraw money from an account
     * @param accountId The account to withdraw from
     * @param amount The amount to withdraw
     * @return true if withdrawal was successful, false otherwise
     */
    public boolean withdraw(String accountId, BigDecimal amount) {
        // 1. Find the account by accountId
        Account account = accounts.get(accountId);
        // 2. Check if account exists
        if (account == null) {
            return false;
        }
        // 3. Call account.withdraw(amount) - returns boolean
        return account.withdraw(amount);
    }

    /**
     * Transfer money from one account to another
     * @param fromAccountId Source account
     * @param toAccountId Destination account
     * @param amount Amount to transfer
     * @return true if transfer was successful, false otherwise
     */
    public boolean transfer(String fromAccountId, String toAccountId, BigDecimal amount) {
        // 1. Validate accounts are different
        if (fromAccountId.equals(toAccountId)) {
            return false; // Cannot transfer to same account
        }
        
        // 2. Find both accounts from the Map
        Account fromAccount = accounts.get(fromAccountId);
        Account toAccount = accounts.get(toAccountId);
        
        // 3. Validate both accounts exist
        if (fromAccount == null || toAccount == null) {
            return false;
        }
        
        // 4. Withdraw from source account
        boolean withdrawn = fromAccount.withdraw(amount);
        
        // 5. If withdrawal succeeds, deposit to destination account
        if (withdrawn) {
            boolean deposited = toAccount.deposit(amount);
            // 6. Return true only if both operations succeed
            return deposited;
        }
        
        return false;
    }

    /**
     * Get an account by its ID
     * @param accountId The account ID
     * @return The Account object, or null if not found
     */
    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    /**
     * Get the balance of an account
     * @param accountId The account ID
     * @return The balance, or null if account not found
     */
    public BigDecimal getBalance(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            return null;
        }
        return account.getBalance();
    }

    /**
     * Get all accounts (for testing/debugging)
     * @return Map of all accounts
     */
    public Map<String, Account> getAllAccounts() {
        // Return a copy of the accounts Map (encapsulation!)
        return new HashMap<>(accounts);
    }
}
