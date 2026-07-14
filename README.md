# Online Reservation System

A complete Java Swing desktop application implementing an **Online Reservation System** for the **OASIS Infobyte Java Development Internship**. It utilizes a modern GUI, JDBC, and SQLite database under the MVC (Model-View-Controller) design pattern.

---

## Project Overview

The Online Reservation System is designed to manage train bookings and ticket cancellations. It features a secure login portal, a reservation dashboard for booking tickets with auto-populating train information, automatic PNR generation, and a ticket cancellation utility that fetches and deletes reservation records.

---

## Features

- **Secure Login Module**: Authenticates administrators with default credentials (`admin`/`admin123`).
- **Train Booking Dashboard**:
  - Validates passenger names, stations, dates (`yyyy-MM-dd`), and classes.
  - Automatically maps train numbers to train names (e.g., 101 -> Rajdhani Express).
  - Automatically generates a unique, sequential PNR (e.g., `PNR20260001`).
- **Ticket Cancellation Module**:
  - Fetches booking details directly using a PNR number.
  - Confirms ticket cancellation before removing it from the SQLite database.
- **Embedded Database**: Automatic initialization and creation of the SQLite database and its schema on startup, requiring zero server setup.
- **Modern GUI Design**: Features centered windows, professional color palettes, card views, and clean grid layouts.

---

## Technology Stack

- **Language:** Java 17
- **GUI Framework:** Java Swing / AWT
- **Build Tool:** Maven 3+
- **Database:** SQLite
- **Driver:** JDBC (SQLite JDBC Driver)

---

## Project Structure

```text
OnlineReservationSystem/
│
├── pom.xml
├── README.md
├── database/
│   └── reservation.db (auto-created)
│
├── src/main/java/
│   ├── Main.java              # Main Application Entry Point
│   ├── model/
│   │   └── Reservation.java   # Reservation Entity POJO
│   ├── dao/
│   │   ├── ReservationDAO.java      # Data Access Object Interface
│   │   └── ReservationDAOImpl.java  # JDBC SQLite Implementation
│   ├── database/
│   │   └── DatabaseHelper.java      # DB Connection & Schema Setup
│   ├── service/
│   │   └── ReservationService.java  # Business Logic & Validation
│   ├── ui/
│   │   ├── LoginFrame.java          # Authentication GUI
│   │   ├── DashboardFrame.java      # Reservation Form GUI
│   │   └── CancellationFrame.java   # Ticket Cancellation GUI
│   └── utils/
│       └── DateValidator.java       # Strict Date Parser
│
└── src/main/resources/
```

---

## Database Setup

The application is built on top of SQLite, a self-contained, serverless database engine. 
- You do not need to install any external database servers or configure credentials.
- The application will automatically create the `database/` folder and `reservation.db` file when run for the first time.
- The `reservations` table and constraints are generated on initial startup.

---

## How to Run

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Apache Maven

### Command Line Execution
1. Navigate to the project root directory:
   ```cmd
   cd "Online Reservation System"
   ```
2. Build the project and package it into a runnable JAR:
   ```cmd
   mvn clean package
   ```
3. Run the packaged JAR file:
   ```cmd
   java -jar target/online-reservation-system-1.0-SNAPSHOT-jar-with-dependencies.jar
   ```

### Running from an IDE
1. Open IntelliJ IDEA or Eclipse.
2. Select **Open** or **Import Project** and target the directory containing `pom.xml`.
3. Let the IDE import the Maven dependencies.
4. Run the main class `Main.java` (located under `src/main/java/Main.java`).

---

## Screenshots

*(Place screenshots here)*
- **Login Window**: Prompts for administrator username and password.
- **Reservation Dashboard**: Displays booking form with auto-populating train list.
- **Cancellation Screen**: Fetches reservation by PNR and processes cancellation.
