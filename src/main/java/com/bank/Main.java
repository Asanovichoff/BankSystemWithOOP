package com.bank;

import com.bank.model.Account;
import com.bank.model.CheckingAccount;
import com.bank.model.Customer;
import com.bank.model.SavingsAccount;
import com.bank.service.AccountService;
import com.bank.service.CustomerService;
import java.math.BigDecimal;

/**
 * Main class - Entry point for the Bank System
 * Demonstrates how all components work together
 * 
 * This class:
 * - Creates services
 * - Registers customers
 * - Opens accounts
 * - Performs banking operations
 * - Tests the complete system
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("🏦 Welcome to the Bank System!\n");
        
        // Create service instances
        CustomerService customerService = new CustomerService();
        AccountService accountService = new AccountService();
        
        // Register a new customer
        System.out.println("👤 Registering new customer...");
        Customer customer = customerService.registerCustomer(
            "Akan", 
            "Abdi", 
            "akan@example.com", 
            "1234567890", 
            "123 Main St, Anytown, USA"
        );
        displayCustomerInfo(customer);
        
        // Create a savings account for the customer
        System.out.println("📝 Opening Savings Account...");
        SavingsAccount savingsAccount = accountService.createSavingsAccount(
            customer.getCustomerId(), 
            new BigDecimal("1000.00")
        );
        customerService.linkAccountToCustomer(customer.getCustomerId(), savingsAccount.getAccountId());
        displayAccountInfo(savingsAccount);
        
        // Create a checking account for the customer
        System.out.println("📝 Opening Checking Account...");
        CheckingAccount checkingAccount = accountService.createCheckingAccount(
            customer.getCustomerId(), 
            new BigDecimal("500.00")
        );
        customerService.linkAccountToCustomer(customer.getCustomerId(), checkingAccount.getAccountId());
        displayAccountInfo(checkingAccount);
        
        // Perform banking operations
        System.out.println("💰 Performing banking operations...\n");
        
        // 1. Deposit money into savings account
        System.out.println("1. Depositing $500.00 into Savings Account...");
        accountService.deposit(savingsAccount.getAccountId(), new BigDecimal("500.00"));
        
        // 2. Withdraw money from savings account
        System.out.println("2. Withdrawing $200.00 from Savings Account...");
        accountService.withdraw(savingsAccount.getAccountId(), new BigDecimal("200.00"));
        
        // 3. Deposit money into checking account
        System.out.println("3. Depositing $300.00 into Checking Account...");
        accountService.deposit(checkingAccount.getAccountId(), new BigDecimal("300.00"));
        
        // 4. Transfer money from savings to checking
        System.out.println("4. Transferring $100.00 from Savings to Checking...");
        accountService.transfer(
            savingsAccount.getAccountId(), 
            checkingAccount.getAccountId(), 
            new BigDecimal("100.00")
        );
        
        // Display final balances (refresh from service to get latest state)
        System.out.println("\n📊 Final Account Balances:");
        System.out.println("\nSavings Account:");
        Account updatedSavings = accountService.getAccount(savingsAccount.getAccountId());
        displayAccountInfo(updatedSavings);
        System.out.println("\nChecking Account:");
        Account updatedChecking = accountService.getAccount(checkingAccount.getAccountId());
        displayAccountInfo(updatedChecking);
        
        // Refresh customer info to show updated account count
        customer = customerService.getCustomer(customer.getCustomerId());
        System.out.println("\n👤 Updated Customer Info:");
        displayCustomerInfo(customer);
        
        System.out.println("\n✅ Bank System demo complete!");
    }
    
    /**
     * Helper method to display account information
     */
    private static void displayAccountInfo(Account account) {
        System.out.println("Account ID: " + account.getAccountId());
        System.out.println("Type: " + account.getAccountType());
        System.out.println("Balance: $" + account.getBalance());
        System.out.println("Transactions: " + account.getTransactionCount());
        System.out.println("Active: " + account.isActive());
        System.out.println("---");
    }
    
    /**
     * Helper method to display customer information
     */
    private static void displayCustomerInfo(Customer customer) {
        System.out.println("Customer ID: " + customer.getCustomerId());
        System.out.println("Name: " + customer.getFirstName() + " " + customer.getLastName());
        System.out.println("Email: " + customer.getEmail());
        System.out.println("Accounts: " + customer.getAccountIds().size());
        System.out.println("---");
    }
}
