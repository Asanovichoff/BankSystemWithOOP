package com.bank.service;

import com.bank.model.Customer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CustomerService - Service layer for customer operations
 * Demonstrates Service Layer pattern and customer management
 * 
 * This class handles:
 * - Registering new customers
 * - Finding customers by ID
 * - Linking accounts to customers
 * - Managing customer information
 */
public class CustomerService {
    // In-memory storage for customers (key: customerId, value: Customer)
    private Map<String, Customer> customers;

    // Constructor
    public CustomerService() {
        this.customers = new HashMap<>();
    }

    /**
     * Register a new customer
     * @param firstName Customer's first name
     * @param lastName Customer's last name
     * @param email Customer's email
     * @param phoneNumber Customer's phone number
     * @param address Customer's address
     * @return The created Customer object
     */
    public Customer registerCustomer(String firstName, String lastName, String email, 
                                     String phoneNumber, String address) {
        Customer customer = new Customer(firstName, lastName, email, phoneNumber, address);
        customers.put(customer.getCustomerId(), customer);
        return customer;
    }

    /**
     * Get a customer by their ID
     * @param customerId The customer ID
     * @return The Customer object, or null if not found
     */
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    /**
     * Link an account to a customer
     * This method connects a customer with one of their accounts
     * @param customerId The customer ID
     * @param accountId The account ID to link
     * @return true if linking was successful, false otherwise
     */
    public boolean linkAccountToCustomer(String customerId, String accountId) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            customer.addAccount(accountId);
            return true;
        }
        return false;
    }

    /**
     * Get all account IDs for a customer
     * @param customerId The customer ID
     * @return List of account IDs, or null if customer not found
     */
    public List<String> getCustomerAccountIds(String customerId) {
        Customer customer = customers.get(customerId);
        if (customer != null) {
            return customer.getAccountIds();
        }
        return null;
    }

    /**
     * Update customer information
     * @param customerId The customer ID
     * @param firstName New first name (null to keep unchanged)
     * @param lastName New last name (null to keep unchanged)
     * @param email New email (null to keep unchanged)
     * @param phoneNumber New phone number (null to keep unchanged)
     * @param address New address (null to keep unchanged)
     * @return true if update was successful, false if customer not found
     */
    public boolean updateCustomer(String customerId, String firstName, String lastName,
                                  String email, String phoneNumber, String address) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            return false;
        }
        
        if (firstName != null) {
            customer.setFirstName(firstName);
        }
        if (lastName != null) {
            customer.setLastName(lastName);
        }
        if (email != null) {
            customer.setEmail(email);
        }
        if (phoneNumber != null) {
            customer.setPhoneNumber(phoneNumber);
        }
        if (address != null) {
            customer.setAddress(address);
        }
        
        return true;
    }

    /**
     * Get all customers (for testing/debugging)
     * @return Map of all customers
     */
    public Map<String, Customer> getAllCustomers() {
        return new HashMap<>(customers);
    }

    /**
     * Check if a customer exists
     * @param customerId The customer ID to check
     * @return true if customer exists, false otherwise
     */
    public boolean customerExists(String customerId) {
        return customers.containsKey(customerId);
    }
}
