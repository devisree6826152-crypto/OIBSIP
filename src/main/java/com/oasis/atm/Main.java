package com.oasis.atm;

/**
 * Main application entry point for the ATM Interface application.
 * Initializes the Bank repository, populates pre-configured test accounts, and boots the ATM controller.
 */
public class Main {

    /**
     * Application main method.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        // Initialize Bank Repository
        Bank bank = new Bank();

        // Populate sample accounts for testing
        // Account 1: User ID: user101, PIN: 1234, Account ID: ACC1001, Balance: ₹10,000.00
        Account acc1 = new Account("user101", "1234", "ACC1001", 10000.00);

        // Account 2: User ID: user102, PIN: 5678, Account ID: ACC1002, Balance: ₹25,000.00
        Account acc2 = new Account("user102", "5678", "ACC1002", 25000.00);

        // Account 3: User ID: user103, PIN: 9999, Account ID: ACC1003, Balance: ₹50,000.00
        Account acc3 = new Account("user103", "9999", "ACC1003", 50000.00);

        bank.addAccount(acc1);
        bank.addAccount(acc2);
        bank.addAccount(acc3);

        // Launch ATM System Interface
        ATM atm = new ATM(bank);
        atm.start();
    }
}
