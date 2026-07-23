package com.oasis.atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages bank accounts, user authentication, and account lookups.
 * Uses an ArrayList to store Account objects in memory.
 */
public class Bank {
    private final List<Account> accounts;

    /**
     * Constructs a new Bank repository with an empty account list.
     */
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    /**
     * Registers a new account into the bank repository.
     *
     * @param account The Account instance to add.
     */
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Cannot add null account.");
        }
        if (findAccountByUserId(account.getUserId()) != null) {
            throw new IllegalArgumentException("Account with User ID '" + account.getUserId() + "' already exists.");
        }
        if (findAccountByAccountId(account.getAccountId()) != null) {
            throw new IllegalArgumentException("Account with Account ID '" + account.getAccountId() + "' already exists.");
        }
        this.accounts.add(account);
    }

    /**
     * Finds an account by matching the User ID (case-insensitive).
     *
     * @param userId The User ID to search for.
     * @return Account if found, null otherwise.
     */
    public Account findAccountByUserId(String userId) {
        if (userId == null) return null;
        for (Account acc : accounts) {
            if (acc.getUserId().equalsIgnoreCase(userId.trim())) {
                return acc;
            }
        }
        return null;
    }

    /**
     * Finds an account by matching the Account ID (case-insensitive).
     *
     * @param accountId The Account ID to search for.
     * @return Account if found, null otherwise.
     */
    public Account findAccountByAccountId(String accountId) {
        if (accountId == null) return null;
        for (Account acc : accounts) {
            if (acc.getAccountId().equalsIgnoreCase(accountId.trim())) {
                return acc;
            }
        }
        return null;
    }

    /**
     * Authenticates a user given their User ID and PIN.
     *
     * @param userId The User ID string.
     * @param pin    The PIN string.
     * @return Account instance if authentication succeeds, null if credentials fail.
     */
    public Account authenticateUser(String userId, String pin) {
        Account acc = findAccountByUserId(userId);
        if (acc != null && acc.validatePin(pin)) {
            return acc;
        }
        return null;
    }

    /**
     * Gets an unmodifiable list of all registered bank accounts.
     *
     * @return Unmodifiable list of Account objects.
     */
    public List<Account> getAllAccounts() {
        return Collections.unmodifiableList(accounts);
    }
}
