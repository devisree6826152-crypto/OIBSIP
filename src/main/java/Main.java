import database.DatabaseHelper;
import ui.LoginFrame;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Main application entry point for the Online Reservation System.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Initialize SQLite Database Schema
        try {
            System.out.println("Initializing database connection...");
            try (Connection conn = DatabaseHelper.getConnection()) {
                if (conn != null) {
                    System.out.println("Database loaded successfully at: " + conn.getMetaData().getURL());
                }
            }
        } catch (SQLException e) {
            System.err.println("Critical Error: Could not connect to database on startup.");
            e.printStackTrace();
            
            // Show critical error dialog and exit if database cannot be initialized
            JOptionPane.showMessageDialog(null,
                    "Unable to initialize database: " + e.getMessage() + "\nThe application will now close.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // 2. Set System Look & Feel for a cleaner, modern look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system Look & Feel. Falling back to default.");
        }

        // 3. Launch Login screen on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
