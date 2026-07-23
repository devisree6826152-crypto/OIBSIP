# Console-Based ATM Interface Application (Java 17 & Maven)

A complete, production-grade, console-based **ATM Interface Application** built using **Java 17** and **Object-Oriented Programming (OOP)** principles for the **OASIS Infobyte Java Development Internship**.

---

## 📋 Table of Contents

- [Project Description](#-project-description)
- [Key Features](#-key-features)
- [Technologies Used](#-technologies-used)
- [Object-Oriented Programming (OOP) Concepts](#-object-oriented-programming-oop-concepts)
- [UML Class Diagram](#-uml-class-diagram)
- [Project Directory Structure](#-project-directory-structure)
- [Sample Login Credentials](#-sample-login-credentials)
- [Build Instructions](#-build-instructions)
- [Maven Commands](#-maven-commands)
- [Run Instructions](#-run-instructions)
- [Sample Console Output](#-sample-console-output)
- [Screenshots Placeholder](#-screenshots-placeholder)
- [Future Enhancements](#-future-enhancements)

---

## 📄 Project Description

The **Oasis Infobyte ATM System** simulates a real-world Automated Teller Machine. It offers secure user authentication with PIN attempt lockouts, real-time balance inquiries, positive amount deposits, fund withdrawals with overdraft prevention, intra-bank transfers with confirmation cards, printable bordered receipts, tabular transaction histories with automatic opening balance tracking, and session duration logging with exit confirmation loops.

The application is built on **Java 17** and managed via **Maven**, maintaining a clean modular architecture under package `com.oasis.atm`.

---

## ✨ Key Features

1. **Professional Welcome Screen & Secure Login**:
   - Formatted ASCII welcome banner upon launch.
   - User ID & PIN authentication with PIN masking support (`Console.readPassword()`).
   - Tracks and displays remaining login attempts (maximum 3 attempts).
   - Post-login display card displaying User ID, Account ID, Current Balance, and `✓ Login Successful`.
2. **Standard 6-Option Main Menu**:
   - `1. Check Balance`
   - `2. Transaction History`
   - `3. Deposit`
   - `4. Withdraw`
   - `5. Transfer`
   - `6. Quit`
3. **Bordered Transaction Receipts**:
   - Displays a boxed receipt after every successful deposit, withdrawal, or transfer with:
     - Transaction ID
     - Transaction Type
     - Amount
     - Account Number
     - Updated Balance
     - Date & Time
     - Status (`SUCCESS`)
4. **Enhanced Transaction History Table**:
   - Includes 1-indexed row number (`No.`), `Transaction ID`, `Date & Time`, `Transaction Type`, `Amount`, `Balance After Transaction`, and `Details`.
   - Automatically records an `OPENING_BALANCE` transaction (`TXN1001`) on account creation.
5. **Transfer Confirmation Card**:
   - Displays a dedicated transfer summary card showing sender account, recipient account, transferred amount, remaining balance, and timestamp.
6. **Session Duration & Summary**:
   - Tracks `Session Start Time`, `Session End Time`, and calculates human-readable `Session Duration` (e.g. `0m 45s`).
   - Displays a complete Session Summary showing total deposits, withdrawals, transfers sent/received, transaction count, final balance, and session duration.
7. **Exit Confirmation Loop**:
   - Prompts `Are you sure you want to quit? (Y/N)` when option 6 is selected. Returns to main menu if `N`; exits cleanly if `Y`.
8. **Robust Input Validation (`InputHelper`)**:
   - Prevents `InputMismatchException` crashes and handles empty inputs, non-numeric values, negative/zero amounts, self-transfers, non-existent accounts, and over-balance withdrawals.

---

## 🛠️ Technologies Used

- **Programming Language**: Java 17 (LTS)
- **Build & Dependency Management**: Apache Maven 3.6+
- **Input Parsing Utilities**: Java `Scanner` & `java.io.Console`
- **Date & Time API**: `java.time.LocalDateTime`, `java.time.format.DateTimeFormatter`, `java.time.Duration`
- **Concurrency & State**: `java.util.concurrent.atomic.AtomicInteger` (thread-safe unique transaction IDs)

---

## 🏗️ Object-Oriented Programming (OOP) Concepts

- **Encapsulation**: Account attributes (`userId`, `pin`, `balance`) are marked `private`. Mutations are restricted to validated domain methods (`deposit()`, `withdraw()`, `transfer()`).
- **Single Responsibility Principle (SRP)**:
  - `Account`: Financial state and business rules.
  - `Transaction`: Transaction entity and string formatting.
  - `Bank`: In-memory repository and account lookups.
  - `InputHelper`: Safe console reading and validation.
  - `ATM`: Application state, receipt cards, and user interaction loop.
  - `Main`: Data bootstrapping and entry point.
- **Abstraction**: Encapsulates complexity behind clean public method contracts.

---

## 📊 UML Class Diagram

```mermaid
classDiagram
    class Main {
        +main(args: String[])
    }

    class ATM {
        -Bank bank
        -Scanner scanner
        -Account currentAccount
        -LocalDateTime sessionStartTime
        -LocalDateTime sessionEndTime
        -double sessionTotalDeposits
        -double sessionTotalWithdrawals
        -double sessionTotalTransfersSent
        -double sessionTotalTransfersReceived
        -int sessionTransactionCount
        +start()
        -login() boolean
        -displayLoginSuccessCard()
        -menuLoop()
        -displayMenu()
        -handleCheckBalance()
        -handleTransactionHistory()
        -handleDeposit()
        -handleWithdrawal()
        -handleTransfer()
        -handleQuit()
        -printSuccessReceipt(title: String, txn: Transaction)
    }

    class Bank {
        -List~Account~ accounts
        +addAccount(account: Account)
        +findAccountByUserId(userId: String) Account
        +findAccountByAccountId(accountId: String) Account
        +authenticateUser(userId: String, pin: String) Account
        +getAllAccounts() List~Account~
    }

    class Account {
        -String userId
        -String pin
        -String accountId
        -double balance
        -List~Transaction~ transactionHistory
        +validatePin(inputPin: String) boolean
        +deposit(amount: double) Transaction
        +withdraw(amount: double) Transaction
        +transfer(recipient: Account, amount: double) Transaction
        +getBalance() double
        +getTransactionHistory() List~Transaction~
    }

    class Transaction {
        -AtomicInteger ID_COUNTER$
        -String transactionId
        -TransactionType type
        -double amount
        -double postBalance
        -LocalDateTime timestamp
        -String details
        +formatCurrency(value: double)$ String
        +toTableRow(index: int) String
    }

    class TransactionType {
        <<enumeration>>
        OPENING_BALANCE
        DEPOSIT
        WITHDRAWAL
        TRANSFER_SENT
        TRANSFER_RECEIVED
        +getDisplayName() String
    }

    class InputHelper {
        +readNonEmptyString(scanner: Scanner, prompt: String)$ String
        +readPin(scanner: Scanner, prompt: String)$ String
        +readInt(scanner: Scanner, prompt: String, min: int, max: int)$ int
        +readDouble(scanner: Scanner, prompt: String, minStrict: double)$ double
        +readConfirmation(scanner: Scanner, prompt: String)$ boolean
    }

    Main ..> Bank : initializes
    Main ..> ATM : starts
    ATM --> Bank : queries
    ATM --> Account : operates on
    ATM ..> InputHelper : parses input
    Bank "1" *-- "*" Account : manages
    Account "1" *-- "*" Transaction : contains
    Transaction --> TransactionType : references
```

---

## 📁 Project Directory Structure

```text
OIBSIP/
├── pom.xml                                    # Maven Configuration
├── README.md                                  # Documentation
└── src/
    └── main/
        └── java/
            └── com/
                └── oasis/
                    └── atm/
                        ├── Main.java          # Bootstrapper & Entry Point
                        ├── ATM.java           # Menu Controller & Session Engine
                        ├── Account.java       # Account Model & Financial Operations
                        ├── Bank.java          # Bank Repository Manager
                        ├── Transaction.java   # Transaction Entity & Table Generator
                        ├── TransactionType.java # Transaction Type Enumeration
                        └── InputHelper.java   # Input Safety & Masking Utility
```

---

## 🔑 Sample Login Credentials

| User ID | PIN | Account ID | Initial Balance | Role / Notes |
| :--- | :--- | :--- | :--- | :--- |
| `user101` | `1234` | `ACC1001` | `₹10,000.00` | Primary Test Account |
| `user102` | `5678` | `ACC1002` | `₹25,000.00` | Recipient Account |
| `user103` | `9999` | `ACC1003` | `₹50,000.00` | High-Balance Account |

---

## ⚙️ Build Instructions & Maven Commands

### Prerequisites
- JDK 17 or higher
- Apache Maven 3.6+

### Commands

1. **Compile Project**:
   ```cmd
   mvn compile
   ```

2. **Package Executable JAR**:
   ```cmd
   mvn package -DskipTests
   ```

3. **Run via Maven Exec Plugin**:
   ```cmd
   mvn exec:java
   ```

---

## 🏃 Run Instructions

Execute the standalone packaged fat JAR:
```cmd
java -jar target/atm-interface-1.0-SNAPSHOT-jar-with-dependencies.jar
```

---

## 💻 Sample Console Output

```text
=====================================================
            OASIS INFOBYTE ATM SYSTEM                
=====================================================
      Welcome to Secure Banking Services             
=====================================================

====================== SECURE LOGIN ======================
Enter User ID: user101
Enter PIN: ****

-----------------------------------------------------
  ✓ Login Successful!
  User ID         : user101
  Account ID      : ACC1001
  Current Balance : ₹10,000.00
-----------------------------------------------------

=====================================================
                    MAIN MENU                        
=====================================================
1. Check Balance
2. Transaction History
3. Deposit
4. Withdraw
5. Transfer
6. Quit
=====================================================
Select an option (1-6): 1

====================== ACCOUNT BALANCE ======================
  User ID         : user101
  Account ID      : ACC1001
  Current Balance : ₹10,000.00
=============================================================

=====================================================
                    MAIN MENU                        
=====================================================
1. Check Balance
2. Transaction History
3. Deposit
4. Withdraw
5. Transfer
6. Quit
=====================================================
Select an option (1-6): 3

=========================== DEPOSIT ===========================
Enter deposit amount: 5000
  ✓ Deposit Successful

+---------------------------------------------------+
| DEPOSIT RECEIPT                                   |
+---------------------------------------------------+
| Transaction ID : TXN1004                          |
| Transaction Type: Deposit                         |
| Amount         : ₹5,000.00                        |
| Account Number : ACC1001                          |
| Updated Balance: ₹15,000.00                       |
| Date & Time    : 2026-07-23 19:21:01              |
| Status         : SUCCESS                          |
+---------------------------------------------------+

=====================================================
                    MAIN MENU                        
=====================================================
1. Check Balance
2. Transaction History
3. Deposit
4. Withdraw
5. Transfer
6. Quit
=====================================================
Select an option (1-6): 5

=========================== TRANSFER ===========================
Available Balance: ₹15,000.00
Enter Recipient Account ID: ACC1002
Enter transfer amount: 4000

-----------------------------------------------------
  ✓ Transfer Successful
  From Account       : ACC1001
  To Account         : ACC1002
  Transferred Amount : ₹4,000.00
  Remaining Balance  : ₹11,000.00
  Date & Time        : 2026-07-23 19:21:01
-----------------------------------------------------

+---------------------------------------------------+
| TRANSFER RECEIPT                                  |
+---------------------------------------------------+
| Transaction ID : TXN1005                          |
| Transaction Type: Transfer Sent                   |
| Amount         : ₹4,000.00                        |
| Account Number : ACC1001                          |
| Updated Balance: ₹11,000.00                       |
| Date & Time    : 2026-07-23 19:21:01              |
| Status         : SUCCESS                          |
+---------------------------------------------------+

=====================================================
                    MAIN MENU                        
=====================================================
1. Check Balance
2. Transaction History
3. Deposit
4. Withdraw
5. Transfer
6. Quit
=====================================================
Select an option (1-6): 2

======================================== TRANSACTION HISTORY ========================================
NO.  | TXN ID       | DATE & TIME         | TRANSACTION TYPE  | AMOUNT       | BALANCE AFTER  | DETAILS
----------------------------------------------------------------------------------------------------
1    | TXN1001      | 2026-07-23 19:21:01 | Opening Balance   | ₹10,000.00   | ₹10,000.00     | Initial Account Opening Deposit
2    | TXN1004      | 2026-07-23 19:21:01 | Deposit           | ₹5,000.00    | ₹15,000.00     | Deposit into Account ACC1001
3    | TXN1005      | 2026-07-23 19:21:01 | Transfer Sent     | ₹4,000.00    | ₹11,000.00     | Transfer to Account ACC1002
================================================================================--------------------

=====================================================
                    MAIN MENU                        
=====================================================
1. Check Balance
2. Transaction History
3. Deposit
4. Withdraw
5. Transfer
6. Quit
=====================================================
Select an option (1-6): 6
Are you sure you want to quit? (Y/N): Y

================ SESSION SUMMARY ================
  User ID                  : user101
  Account ID               : ACC1001
  Total Deposits           : ₹5,000.00
  Total Withdrawals        : ₹0.00
  Total Transfers Sent     : ₹4,000.00
  Total Transfers Received : ₹0.00
  Number of Transactions   : 2
  Final Balance            : ₹11,000.00
  Session Start Time       : 2026-07-23 19:21:01
  Session End Time         : 2026-07-23 19:22:15
  Session Duration         : 1m 14s
=================================================
  Thank you for using Oasis Infobyte ATM. Have a great day!
```

---

## 🖼️ Screenshots Placeholder

*(Place console screenshots here)*
- **Screen 1**: Welcome Banner & Masked Login Prompt
- **Screen 2**: Main Menu & Account Balance Inquiry
- **Screen 3**: Deposit & Withdrawal Receipt Cards
- **Screen 4**: Transfer Confirmation Card & Receipt
- **Screen 5**: Formatted Transaction History Table
- **Screen 6**: Quit Confirmation & Session Summary

---

## 🔮 Future Enhancements

- **Database Persistence**: SQLite / PostgreSQL integration via JDBC or Hibernate.
- **Encrypted PIN Storage**: BCrypt hashing for secure PIN validation.
- **JavaFX / GUI Dashboard**: Rich graphical user interface with card views.
