package ui;

import model.Reservation;
import service.ReservationService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

/**
 * Modern Swing Dashboard containing the Reservation Form.
 */
public class DashboardFrame extends JFrame {

    // UI Style Constants
    private static final Color COLOR_BG = new Color(241, 245, 249);       // Slate 100
    private static final Color COLOR_CARD = new Color(255, 255, 255);     // White
    private static final Color COLOR_PRIMARY = new Color(37, 99, 235);    // Blue 600
    private static final Color COLOR_PRIMARY_HOVER = new Color(29, 78, 216); // Blue 700
    private static final Color COLOR_DANGER = new Color(220, 38, 38);      // Red 600
    private static final Color COLOR_DANGER_HOVER = new Color(185, 28, 28); // Red 700
    private static final Color COLOR_SUCCESS = new Color(22, 163, 74);     // Green 600
    private static final Color COLOR_SUCCESS_HOVER = new Color(21, 128, 61); // Green 700
    private static final Color COLOR_TEXT = new Color(15, 23, 42);        // Slate 900
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139); // Slate 500
    private static final Color COLOR_BORDER = new Color(226, 232, 240);    // Slate 200
    
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 20);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);

    private final ReservationService reservationService;

    // GUI Form Components
    private JTextField txtPassengerName;
    private JTextField txtTrainNumber;
    private JTextField txtTrainName;
    private JComboBox<String> cmbClassType;
    private JTextField txtJourneyDate;
    private JTextField txtSource;
    private JTextField txtDestination;

    public DashboardFrame() {
        super("Online Reservation System - Dashboard");
        this.reservationService = new ReservationService();
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(700, 550);
        setLocationRelativeTo(null); // Center on screen

        JPanel panelRoot = new JPanel(new BorderLayout(0, 10));
        panelRoot.setBackground(COLOR_BG);
        panelRoot.setBorder(new EmptyBorder(15, 20, 20, 20));
        add(panelRoot);

        // --- HEADER PANEL ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(COLOR_CARD);
        panelHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblTitle = new JLabel("Online Reservation Dashboard");
        lblTitle.setFont(FONT_HEADER);
        lblTitle.setForeground(COLOR_PRIMARY);
        panelHeader.add(lblTitle, BorderLayout.WEST);

        JButton btnLogout = createStyledButton("Logout", COLOR_DANGER, COLOR_DANGER_HOVER, Color.WHITE);
        btnLogout.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, 
                    "Are you sure you want to logout?", 
                    "Confirm Logout", 
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                this.dispose();
                SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
            }
        });
        panelHeader.add(btnLogout, BorderLayout.EAST);
        panelRoot.add(panelHeader, BorderLayout.NORTH);

        // --- CENTER FORM PANEL ---
        JPanel panelFormCard = new JPanel(new GridBagLayout());
        panelFormCard.setBackground(COLOR_CARD);
        panelFormCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                        " Ticket Booking Form ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        FONT_LABEL,
                        COLOR_PRIMARY
                ),
                new EmptyBorder(15, 20, 20, 20)
        ));

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(8, 8, 8, 8);
        c.weightx = 1.0;

        // Passenger Name
        c.gridx = 0; c.gridy = 0;
        panelFormCard.add(createFormLabel("Passenger Name"), c);
        
        c.gridx = 1;
        txtPassengerName = createFormTextField();
        panelFormCard.add(txtPassengerName, c);

        // Train Number
        c.gridx = 0; c.gridy = 1;
        panelFormCard.add(createFormLabel("Train Number (e.g. 101-105)"), c);
        
        c.gridx = 1;
        txtTrainNumber = createFormTextField();
        panelFormCard.add(txtTrainNumber, c);

        // Train Name (Read Only)
        c.gridx = 0; c.gridy = 2;
        panelFormCard.add(createFormLabel("Train Name (Auto-populated)"), c);
        
        c.gridx = 1;
        txtTrainName = createFormTextField();
        txtTrainName.setEditable(false);
        txtTrainName.setBackground(COLOR_BG);
        txtTrainName.setForeground(COLOR_TEXT_MUTED);
        panelFormCard.add(txtTrainName, c);

        // Class Type Dropdown
        c.gridx = 0; c.gridy = 3;
        panelFormCard.add(createFormLabel("Class Type"), c);
        
        c.gridx = 1;
        String[] classes = {"Sleeper", "AC 3 Tier", "AC 2 Tier", "First Class"};
        cmbClassType = new JComboBox<>(classes);
        cmbClassType.setFont(FONT_INPUT);
        cmbClassType.setBackground(COLOR_CARD);
        cmbClassType.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
        panelFormCard.add(cmbClassType, c);

        // Journey Date
        c.gridx = 0; c.gridy = 4;
        panelFormCard.add(createFormLabel("Journey Date (yyyy-MM-dd)"), c);
        
        c.gridx = 1;
        txtJourneyDate = createFormTextField();
        txtJourneyDate.setToolTipText("Format: yyyy-MM-dd");
        panelFormCard.add(txtJourneyDate, c);

        // Source Station
        c.gridx = 0; c.gridy = 5;
        panelFormCard.add(createFormLabel("Source Station"), c);
        
        c.gridx = 1;
        txtSource = createFormTextField();
        panelFormCard.add(txtSource, c);

        // Destination Station
        c.gridx = 0; c.gridy = 6;
        panelFormCard.add(createFormLabel("Destination Station"), c);
        
        c.gridx = 1;
        txtDestination = createFormTextField();
        panelFormCard.add(txtDestination, c);

        panelRoot.add(panelFormCard, BorderLayout.CENTER);

        // Add DocumentListener to txtTrainNumber for automatic train name lookup
        txtTrainNumber.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { updateTrainName(); }
            @Override
            public void removeUpdate(DocumentEvent e) { updateTrainName(); }
            @Override
            public void changedUpdate(DocumentEvent e) { updateTrainName(); }

            private void updateTrainName() {
                SwingUtilities.invokeLater(() -> {
                    String numberText = txtTrainNumber.getText().trim();
                    if (numberText.isEmpty()) {
                        txtTrainName.setText("");
                        return;
                    }
                    try {
                        int trainNo = Integer.parseInt(numberText);
                        String trainName = reservationService.getTrainName(trainNo);
                        if (trainName != null) {
                            txtTrainName.setText(trainName);
                        } else {
                            txtTrainName.setText("Not Found");
                        }
                    } catch (NumberFormatException ex) {
                        txtTrainName.setText("Must be numeric");
                    }
                });
            }
        });

        // --- BUTTONS ACTION PANEL ---
        JPanel panelActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        panelActions.setBackground(COLOR_BG);

        JButton btnManageCancellation = createStyledButton("Cancellation Window", COLOR_PRIMARY, COLOR_PRIMARY_HOVER, Color.WHITE);
        btnManageCancellation.addActionListener(e -> {
            this.setVisible(false);
            SwingUtilities.invokeLater(() -> new CancellationFrame(this).setVisible(true));
        });
        panelActions.add(btnManageCancellation);

        JButton btnBookTicket = createStyledButton("Book Ticket", COLOR_SUCCESS, COLOR_SUCCESS_HOVER, Color.WHITE);
        btnBookTicket.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBooking();
            }
        });
        panelActions.add(btnBookTicket);

        panelRoot.add(panelActions, BorderLayout.SOUTH);
    }

    private JLabel createFormLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_TEXT);
        return label;
    }

    private JTextField createFormTextField() {
        JTextField textField = new JTextField();
        textField.setFont(FONT_INPUT);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)
        ));
        return textField;
    }

    private JButton createStyledButton(String text, Color background, Color hoverBackground, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(FONT_BUTTON);
        button.setForeground(foreground);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(background, 1, true),
                new EmptyBorder(8, 16, 8, 16)
        ));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hoverBackground);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(background);
            }
        });
        return button;
    }

    private void handleBooking() {
        String passengerName = txtPassengerName.getText().trim();
        String trainNumStr = txtTrainNumber.getText().trim();
        String classType = (String) cmbClassType.getSelectedItem();
        String journeyDate = txtJourneyDate.getText().trim();
        String source = txtSource.getText().trim();
        String destination = txtDestination.getText().trim();

        // Check empty fields before hitting service to give clean errors
        if (passengerName.isEmpty() || trainNumStr.isEmpty() || journeyDate.isEmpty() || source.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields are required. Please fill in all details.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int trainNumber;
        try {
            trainNumber = Integer.parseInt(trainNumStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Train Number must be numeric.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Reservation reservation = new Reservation(null, passengerName, trainNumber, "", classType, journeyDate, source, destination);

        try {
            // Book through service
            Reservation booked = reservationService.bookTicket(reservation);
            
            // Build Confirmation Dialog content
            StringBuilder msg = new StringBuilder();
            msg.append("🎉 Ticket Booked Successfully! 🎉\n\n");
            msg.append("PNR:             ").append(booked.getPnr()).append("\n");
            msg.append("Passenger:       ").append(booked.getPassengerName()).append("\n");
            msg.append("Train Number:    ").append(booked.getTrainNumber()).append("\n");
            msg.append("Train Name:      ").append(booked.getTrainName()).append("\n");
            msg.append("Class:           ").append(booked.getClassType()).append("\n");
            msg.append("Journey Date:    ").append(booked.getJourneyDate()).append("\n");
            msg.append("From:            ").append(booked.getSourceStation()).append("\n");
            msg.append("To:              ").append(booked.getDestinationStation()).append("\n");

            JOptionPane.showMessageDialog(this,
                    msg.toString(),
                    "Booking Confirmation",
                    JOptionPane.INFORMATION_MESSAGE);

            // Reset Form Fields
            clearForm();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void clearForm() {
        txtPassengerName.setText("");
        txtTrainNumber.setText("");
        txtTrainName.setText("");
        cmbClassType.setSelectedIndex(0);
        txtJourneyDate.setText("");
        txtSource.setText("");
        txtDestination.setText("");
    }
}
