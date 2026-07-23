package com.oasis.atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a user's bank account in the ATM application.
 * Follows encapsulation best practices with private fields, validation logic, and transaction history tracking.
 */
public class Account {
    private String userId;
    private String pin;
    private String accountId;
    private double balance;
    private final List<Transaction> transactionHistory;

    /**
     * Constructs a new Account object and records an initial Opening Balance transaction.
     *
     * @param userId         The unique user identifier for authentication.
     * @param pin            The secret Personal Identification Number.
     * @param accountId      The unique bank account number/ID.
     * @param initialBalance The starting balance of the account (must be non-negative).
     */
    public Account(String userId, String pin, String accountId, double initialBalance) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("User ID cannot be empty.");
        }
        if (pin == null || pin.isBlank()) {
            throw new IllegalArgumentException("PIN cannot be empty.");
        }
        if (accountId == null || accountId.isBlank()) {
            throw new IllegalArgumentException("Account ID cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.userId = userId;
        this.pin = pin;
        this.accountId = accountId;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();

        // Requirement: Automatically record an Opening Balance transaction upon creation
        Transaction openingTransaction = new Transaction(
                TransactionType.OPENING_BALANCE,
                initialBalance,
                initialBalance,
                "Initial Account Opening Deposit"
        );
        this.transactionHistory.add(openingTransaction);
    }

    /**
     * Validates if the provided input PIN matches the stored account PIN.
     *
     * @param inputPin PIN string entered by user.
     * @return true if valid match, false otherwise.
     */
    public boolean validatePin(String inputPin) {
        return this.pin != null && this.pin.equals(inputPin);
    }

    /**
     * Deposits a positive monetary amount into the account.
     *
     * @param amount Positive amount to deposit.
     * @return The recorded Transaction instance.
     * @throws IllegalArgumentException if amount is non-positive.
     */
    public synchronized Transaction deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        this.balance += amount;
        Transaction transaction = new Transaction(
                TransactionType.DEPOSIT,
                amount,
                this.balance,
                "Deposit into Account " + accountId
        );
        this.transactionHistory.add(transaction);
        return transaction;
    }

    /**
     * Withdraws a specified monetary amount from the account balance.
     *
     * @param amount Amount to withdraw.
     * @return The recorded Transaction instance.
     * @throws IllegalArgumentException if amount is non-positive or exceeds available balance.
     */
    public synchronized Transaction withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException(
                    "Insufficient Funds. Available balance: " + Transaction.formatCurrency(this.balance)
            );
        }
        this.balance -= amount;
        Transaction transaction = new Transaction(
                TransactionType.WITHDRAWAL,
                amount,
                this.balance,
                "Withdrawal from Account " + accountId
        );
        this.transactionHistory.add(transaction);
        return transaction;
    }

    /**
     * Transfers funds from this account to a recipient account.
     *
     * @param recipient The target Account object.
     * @param amount    The positive transfer amount.
     * @return The recorded sender Transaction instance.
     * @throws IllegalArgumentException if transfer parameters are invalid or funds are insufficient.
     */
    public synchronized Transaction transfer(Account recipient, double amount) {
        if (recipient == null) {
            throw new IllegalArgumentException("Invalid Account Number: Recipient account does not exist.");
        }
        if (recipient.getAccountId().equalsIgnoreCase(this.accountId)) {
            throw new IllegalArgumentException("Cannot transfer money to your own account.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException(
                    "Insufficient Funds. Available balance: " + Transaction.formatCurrency(this.balance)
            );
        }

        // Deduct from sender
        this.balance -= amount;
        Transaction senderTxn = new Transaction(
                TransactionType.TRANSFER_SENT,
                amount,
                this.balance,
                "Transfer to Account " + recipient.getAccountId()
        );
        this.transactionHistory.add(senderTxn);

        // Deposit to recipient & record complementary transaction
        synchronized (recipient) {
            recipient.balance += amount;
            Transaction recipientTxn = new Transaction(
                    TransactionType.TRANSFER_RECEIVED,
                    amount,
                    recipient.balance,
                    "Transfer from Account " + this.accountId
            );
            recipient.transactionHistory.add(recipientTxn);
        }

        return senderTxn;
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Gets an unmodifiable view of the account's transaction history.
     *
     * @return List of Transaction objects.
     */
    public List<Transaction> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }
}
