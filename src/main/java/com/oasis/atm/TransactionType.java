package com.oasis.atm;

/**
 * Enumeration representing the types of transactions supported by the ATM application.
 */
public enum TransactionType {
    OPENING_BALANCE("Opening Balance"),
    DEPOSIT("Deposit"),
    WITHDRAWAL("Withdrawal"),
    TRANSFER_SENT("Transfer Sent"),
    TRANSFER_RECEIVED("Transfer Received");

    private final String displayName;

    TransactionType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Gets the human-readable display name of the transaction type.
     *
     * @return Formatted string representation of the transaction type.
     */
    public String getDisplayName() {
        return displayName;
    }
}
