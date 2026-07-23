package com.oasis.atm;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Controller class for the ATM Interface application.
 * Manages authentication, menu dispatching, session time tracking, transfer confirmations,
 * receipts, aligned history table rendering, and exit confirmation loop.
 */
public class ATM {
    private static final int MAX_PIN_ATTEMPTS = 3;
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final Bank bank;
    private final Scanner scanner;
    private Account currentAccount;

    // Session Statistics & Duration Tracking
    private LocalDateTime sessionStartTime;
    private LocalDateTime sessionEndTime;
    private double sessionTotalDeposits = 0.0;
    private double sessionTotalWithdrawals = 0.0;
    private double sessionTotalTransfersSent = 0.0;
    private double sessionTotalTransfersReceived = 0.0;
    private int sessionTransactionCount = 0;

    /**
     * Constructs an ATM instance connected to a given Bank repository.
     *
     * @param bank Bank instance containing accounts.
     */
    public ATM(Bank bank) {
        if (bank == null) {
            throw new IllegalArgumentException("Bank repository cannot be null.");
        }
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the ATM system entry loop, initiating authentication and menu dispatch.
     */
    public void start() {
        printBanner();
        if (login()) {
            this.sessionStartTime = LocalDateTime.now();
            displayLoginSuccessCard();
            menuLoop();
        } else {
            System.out.println("\n⛔ Security Alert: Maximum PIN attempts exceeded. Program terminating.\n");
        }
    }

    /**
     * Requirement 1: Professional Welcome Banner.
     */
    private void printBanner() {
        System.out.println("=====================================================");
        System.out.println("            OASIS INFOBYTE ATM SYSTEM                ");
        System.out.println("=====================================================");
        System.out.println("      Welcome to Secure Banking Services             ");
        System.out.println("=====================================================\n");
    }

    /**
     * Requirement 2: Login Improvements with PIN attempt tracking and masked PIN reader.
     *
     * @return true if authenticated successfully, false if login fails after max attempts.
     */
    private boolean login() {
        System.out.println("====================== SECURE LOGIN ======================");
        
        String userId = InputHelper.readNonEmptyString(scanner, "Enter User ID: ");
        Account account = bank.findAccountByUserId(userId);

        if (account == null) {
            System.out.println("  ✗ Invalid User ID: Account '" + userId + "' does not exist.");
            return false;
        }

        int attempts = 0;
        while (attempts < MAX_PIN_ATTEMPTS) {
            String pin = InputHelper.readPin(scanner, "Enter PIN: ");

            if (account.validatePin(pin)) {
                this.currentAccount = account;
                return true;
            } else {
                attempts++;
                int remaining = MAX_PIN_ATTEMPTS - attempts;
                if (remaining > 0) {
                    System.out.printf("  ✗ Incorrect PIN. Attempts remaining: %d%n%n", remaining);
                }
            }
        }
        return false;
    }

    /**
     * Requirement 2: Post-login confirmation card.
     */
    private void displayLoginSuccessCard() {
        System.out.println("\n-----------------------------------------------------");
        System.out.println("  ✓ Login Successful!");
        System.out.println("  User ID         : " + currentAccount.getUserId());
        System.out.println("  Account ID      : " + currentAccount.getAccountId());
        System.out.println("  Current Balance : " + Transaction.formatCurrency(currentAccount.getBalance()));
        System.out.println("-----------------------------------------------------\n");
    }

    /**
     * Requirement 3 & 8: Main menu loop with Exit Confirmation loop.
     */
    private void menuLoop() {
        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = InputHelper.readInt(scanner, "Select an option (1-6): ", 1, 6);
            System.out.println();

            switch (choice) {
                case 1 -> handleCheckBalance();
                case 2 -> handleTransactionHistory();
                case 3 -> handleDeposit();
                case 4 -> handleWithdrawal();
                case 5 -> handleTransfer();
                case 6 -> {
                    // Requirement 8: Exit confirmation (Y/N)
                    boolean confirmQuit = InputHelper.readConfirmation(scanner, "Are you sure you want to quit? (Y/N): ");
                    if (confirmQuit) {
                        this.sessionEndTime = LocalDateTime.now();
                        handleQuit();
                        exit = true;
                    } else {
                        System.out.println("\nReturning to Main Menu...\n");
                    }
                }
                default -> System.out.println("  ✗ Invalid Menu Choice");
            }
        }
    }

    /**
     * Requirement 3: Professional Main Menu.
     */
    private void displayMenu() {
        System.out.println("=====================================================");
        System.out.println("                    MAIN MENU                        ");
        System.out.println("=====================================================");
        System.out.println("1. Check Balance");
        System.out.println("2. Transaction History");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Quit");
        System.out.println("=====================================================");
    }

    /**
     * Option 1: Check Balance.
     */
    private void handleCheckBalance() {
        System.out.println("====================== ACCOUNT BALANCE ======================");
        System.out.println("  User ID         : " + currentAccount.getUserId());
        System.out.println("  Account ID      : " + currentAccount.getAccountId());
        System.out.println("  Current Balance : " + Transaction.formatCurrency(currentAccount.getBalance()));
        System.out.println("=============================================================\n");
    }

    /**
     * Option 2 & Requirement 5: Better Transaction History Table.
     */
    private void handleTransactionHistory() {
        System.out.println("======================================== TRANSACTION HISTORY ========================================");
        List<Transaction> history = currentAccount.getTransactionHistory();

        if (history.isEmpty()) {
            System.out.println("  No transactions found for this account.");
        } else {
            System.out.printf("%-4s | %-12s | %-19s | %-17s | %-12s | %-14s | %s%n",
                    "NO.", "TXN ID", "DATE & TIME", "TRANSACTION TYPE", "AMOUNT", "BALANCE AFTER", "DETAILS");
            System.out.println("----------------------------------------------------------------------------------------------------");
            int index = 1;
            for (Transaction txn : history) {
                System.out.println(txn.toTableRow(index++));
            }
        }
        System.out.println("================================================================================--------------------\n");
    }

    /**
     * Option 3: Deposit.
     */
    private void handleDeposit() {
        System.out.println("=========================== DEPOSIT ===========================");
        double amount = InputHelper.readDouble(scanner, "Enter deposit amount: ", 0.0);

        try {
            Transaction txn = currentAccount.deposit(amount);
            sessionTotalDeposits += amount;
            sessionTransactionCount++;
            System.out.println("  ✓ Deposit Successful");
            printSuccessReceipt("DEPOSIT RECEIPT", txn);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ Deposit Failed: " + e.getMessage() + "\n");
        }
    }

    /**
     * Option 4: Withdraw.
     */
    private void handleWithdrawal() {
        System.out.println("========================== WITHDRAWAL ==========================");
        System.out.println("Available Balance: " + Transaction.formatCurrency(currentAccount.getBalance()));
        double amount = InputHelper.readDouble(scanner, "Enter withdrawal amount: ", 0.0);

        try {
            Transaction txn = currentAccount.withdraw(amount);
            sessionTotalWithdrawals += amount;
            sessionTransactionCount++;
            System.out.println("  ✓ Withdrawal Successful");
            printSuccessReceipt("WITHDRAWAL RECEIPT", txn);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ Withdrawal Failed: " + e.getMessage() + "\n");
        }
    }

    /**
     * Option 5: Transfer (Requirements 4 & 6).
     */
    private void handleTransfer() {
        System.out.println("=========================== TRANSFER ===========================");
        System.out.println("Available Balance: " + Transaction.formatCurrency(currentAccount.getBalance()));
        String recipientId = InputHelper.readNonEmptyString(scanner, "Enter Recipient Account ID: ");

        Account recipient = bank.findAccountByAccountId(recipientId);
        if (recipient == null) {
            System.out.println("  ✗ Invalid Account Number: Recipient account '" + recipientId + "' not found.\n");
            return;
        }

        if (recipient.getAccountId().equalsIgnoreCase(currentAccount.getAccountId())) {
            System.out.println("  ✗ Transfer Failed: Cannot transfer money to your own account.\n");
            return;
        }

        double amount = InputHelper.readDouble(scanner, "Enter transfer amount: ", 0.0);

        try {
            Transaction txn = currentAccount.transfer(recipient, amount);
            sessionTotalTransfersSent += amount;
            sessionTransactionCount++;

            // Requirement 6: Transfer Confirmation Card
            System.out.println("\n-----------------------------------------------------");
            System.out.println("  ✓ Transfer Successful");
            System.out.println("  From Account       : " + currentAccount.getAccountId());
            System.out.println("  To Account         : " + recipient.getAccountId());
            System.out.println("  Transferred Amount : " + Transaction.formatCurrency(amount));
            System.out.println("  Remaining Balance  : " + Transaction.formatCurrency(currentAccount.getBalance()));
            System.out.println("  Date & Time        : " + txn.getFormattedTimestamp());
            System.out.println("-----------------------------------------------------\n");

            // Requirement 4: Bordered Receipt Card
            printSuccessReceipt("TRANSFER RECEIPT", txn);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ Transfer Failed: " + e.getMessage() + "\n");
        }
    }

    /**
     * Option 6: Quit - Requirement 7 & 12: Session Summary with Start Time, End Time, and Duration.
     */
    private void handleQuit() {
        Duration duration = Duration.between(sessionStartTime, sessionEndTime);
        long minutes = duration.toMinutes();
        long seconds = duration.getSeconds() % 60;
        String formattedDuration = String.format("%dm %ds", minutes, seconds);

        System.out.println("================ SESSION SUMMARY ================");
        System.out.println("  User ID                  : " + currentAccount.getUserId());
        System.out.println("  Account ID               : " + currentAccount.getAccountId());
        System.out.println("  Total Deposits           : " + Transaction.formatCurrency(sessionTotalDeposits));
        System.out.println("  Total Withdrawals        : " + Transaction.formatCurrency(sessionTotalWithdrawals));
        System.out.println("  Total Transfers Sent     : " + Transaction.formatCurrency(sessionTotalTransfersSent));
        System.out.println("  Total Transfers Received : " + Transaction.formatCurrency(sessionTotalTransfersReceived));
        System.out.println("  Number of Transactions   : " + sessionTransactionCount);
        System.out.println("  Final Balance            : " + Transaction.formatCurrency(currentAccount.getBalance()));
        System.out.println("  Session Start Time       : " + sessionStartTime.format(TIME_FORMATTER));
        System.out.println("  Session End Time         : " + sessionEndTime.format(TIME_FORMATTER));
        System.out.println("  Session Duration         : " + formattedDuration);
        System.out.println("=================================================");
        System.out.println("  Thank you for using Oasis Infobyte ATM. Have a great day!\n");
    }

    /**
     * Requirement 4: Bordered Transaction Receipt Card.
     *
     * @param title Header title of the transaction.
     * @param txn   Recorded transaction instance.
     */
    private void printSuccessReceipt(String title, Transaction txn) {
        System.out.println("+---------------------------------------------------+");
        System.out.printf("| %-49s |%n", title);
        System.out.println("+---------------------------------------------------+");
        System.out.printf("| Transaction ID : %-32s |%n", txn.getTransactionId());
        System.out.printf("| Transaction Type: %-31s |%n", txn.getType().getDisplayName());
        System.out.printf("| Amount         : %-32s |%n", Transaction.formatCurrency(txn.getAmount()));
        System.out.printf("| Account Number : %-32s |%n", currentAccount.getAccountId());
        System.out.printf("| Updated Balance: %-32s |%n", Transaction.formatCurrency(txn.getPostBalance()));
        System.out.printf("| Date & Time    : %-32s |%n", txn.getFormattedTimestamp());
        System.out.printf("| Status         : %-32s |%n", "SUCCESS");
        System.out.println("+---------------------------------------------------+\n");
    }
}
