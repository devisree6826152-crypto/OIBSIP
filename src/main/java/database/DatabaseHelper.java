package database;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Helper class to initialize the SQLite database, handle connections,
 * and create the required reservation table if it does not exist.
 */
public class DatabaseHelper {
    private static final String DB_DIR = "database";
    private static final String DB_FILE = "reservation.db";
    private static final String DB_URL = "jdbc:sqlite:" + DB_DIR + File.separator + DB_FILE;

    static {
        // Ensure database directory exists
        File dir = new File(DB_DIR);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (created) {
                System.out.println("Created database directory: " + dir.getAbsolutePath());
            }
        }
        // Initialize Database Tables
        initializeDatabase();
    }

    /**
     * Obtains a connection to the SQLite database.
     * @return Connection object
     * @throws SQLException if database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        // Load the SQLite JDBC driver class explicitly to be safe
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Driver not found: " + e.getMessage());
        }
        return DriverManager.getConnection(DB_URL);
    }

    /**
     * Initializes the database by creating the reservations table if it doesn't exist.
     */
    private static void initializeDatabase() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS reservations (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "pnr TEXT UNIQUE NOT NULL, " +
                "passenger_name TEXT NOT NULL, " +
                "train_number INTEGER NOT NULL, " +
                "train_name TEXT NOT NULL, " +
                "class_type TEXT NOT NULL, " +
                "journey_date TEXT NOT NULL, " +
                "source_station TEXT NOT NULL, " +
                "destination_station TEXT NOT NULL" +
                ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
            System.out.println("Database tables checked/created successfully.");
        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
