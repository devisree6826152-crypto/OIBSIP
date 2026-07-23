package com.oasis.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Represents an individual transaction performed within an Account.
 * Encapsulates unique ID, type, amount, post-transaction balance, timestamp, and details.
 */
public class Transaction {
    // Thread-safe unique transaction ID generator starting from TXN1001
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1001);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final String transactionId;
    private final TransactionType type;
    private final double amount;
    private final double postBalance;
    private final LocalDateTime timestamp;
    private final String details;

    /**
     * Constructs a new Transaction record with automatically assigned unique ID and current timestamp.
     *
     * @param type        The category of transaction (DEPOSIT, WITHDRAWAL, etc.).
     * @param amount      The monetary amount involved in the transaction.
     * @param postBalance The account balance after this transaction was processed.
     * @param details     Additional details (e.g., recipient account ID or description).
     */
    public Transaction(TransactionType type, double amount, double postBalance, String details) {
        this.transactionId = "TXN" + ID_COUNTER.getAndIncrement();
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
        this.timestamp = LocalDateTime.now();
        this.details = (details != null && !details.isBlank()) ? details : "-";
    }

    /**
     * Utility method to format a double value into Indian Rupee currency string (e.g. ₹10,000.00).
     *
     * @param value Monetary value to format.
     * @return Formatted currency string.
     */
    public static String formatCurrency(double value) {
        return String.format("₹%,.2f", value);
    }

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getPostBalance() {
        return postBalance;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        return timestamp.format(DATE_FORMATTER);
    }

    public String getDetails() {
        return details;
    }

    /**
     * Formats transaction as a aligned table row with a 1-indexed sequence number.
     *
     * @param index Row number in table.
     * @return Formatted row string.
     */
    public String toTableRow(int index) {
        return String.format("%-4d | %-12s | %-19s | %-17s | %-12s | %-14s | %s",
                index,
                transactionId,
                getFormattedTimestamp(),
                type.getDisplayName(),
                formatCurrency(amount),
                formatCurrency(postBalance),
                details);
    }

    @Override
    public String toString() {
        return toTableRow(1);
    }
}
