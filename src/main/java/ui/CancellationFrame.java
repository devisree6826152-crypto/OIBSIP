package ui;

import model.Reservation;
import service.ReservationService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.SQLException;

/**
 * Modern Swing ticket cancellation screen.
 */
public class CancellationFrame extends JFrame {

    // UI Style Constants
    private static final Color COLOR_BG = new Color(241, 245, 249);       // Slate 100
    private static final Color COLOR_CARD = new Color(255, 255, 255);     // White
    private static final Color COLOR_PRIMARY = new Color(37, 99, 235);    // Blue 600
    private static final Color COLOR_PRIMARY_HOVER = new Color(29, 78, 216); // Blue 700
    private static final Color COLOR_DANGER = new Color(220, 38, 38);      // Red 600
    private static final Color COLOR_DANGER_HOVER = new Color(185, 28, 28); // Red 700
    private static final Color COLOR_TEXT = new Color(15, 23, 42);        // Slate 900
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139); // Slate 500
    private static final Color COLOR_BORDER = new Color(226, 232, 240);    // Slate 200
    
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_VALUE = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 13);

    private final DashboardFrame parentFrame;
    private final ReservationService reservationService;
    private Reservation currentReservation;

    // GUI Components
    private JTextField txtPnr;
    private JButton btnFetch;
    private JButton btnCancelTicket;
    private JButton btnBack;

    // Detail Labels
    private JLabel valName;
    private JLabel valTrain;
    private JLabel valClass;
    private JLabel valDate;
    private JLabel valRoute;

    public CancellationFrame(DashboardFrame parent) {
        super("Online Reservation System - Cancel Reservation");
        this.parentFrame = parent;
        this.reservationService = new ReservationService();
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        setSize(550, 480);
        setLocationRelativeTo(null); // Center on screen

        // Intercept close to return to parent dashboard
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                goBack();
            }
        });

        JPanel panelRoot = new JPanel(new BorderLayout(0, 15));
        panelRoot.setBackground(COLOR_BG);
        panelRoot.setBorder(new EmptyBorder(15, 20, 20, 20));
        add(panelRoot);

        // --- HEADER ---
        JLabel lblHeader = new JLabel("Ticket Cancellation Portal", JLabel.CENTER);
        lblHeader.setFont(FONT_HEADER);
        lblHeader.setForeground(COLOR_PRIMARY);
        panelRoot.add(lblHeader, BorderLayout.NORTH);

        // --- CENTER CONTAINER ---
        JPanel panelCenter = new JPanel(new BorderLayout(0, 15));
        panelCenter.setBackground(COLOR_BG);
        panelRoot.add(panelCenter, BorderLayout.CENTER);

        // 1. PNR Search Panel
        JPanel panelSearch = new JPanel(new GridBagLayout());
        panelSearch.setBackground(COLOR_CARD);
        panelSearch.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(12, 15, 12, 15)
        ));

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 5, 0, 5);

        c.gridx = 0; c.gridy = 0; c.weightx = 0.2;
        JLabel lblPnr = new JLabel("Enter PNR Number:");
        lblPnr.setFont(FONT_LABEL);
        lblPnr.setForeground(COLOR_TEXT);
        panelSearch.add(lblPnr, c);

        c.gridx = 1; c.weightx = 0.5;
        txtPnr = new JTextField();
        txtPnr.setFont(FONT_INPUT);
        txtPnr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)
        ));
        panelSearch.add(txtPnr, c);

        c.gridx = 2; c.weightx = 0.3;
        btnFetch = createStyledButton("Fetch Details", COLOR_PRIMARY, COLOR_PRIMARY_HOVER, Color.WHITE);
        panelSearch.add(btnFetch, c);

        panelCenter.add(panelSearch, BorderLayout.NORTH);

        // 2. Details Card Panel
        JPanel panelDetails = new JPanel(new GridBagLayout());
        panelDetails.setBackground(COLOR_CARD);
        panelDetails.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                        " Reservation Details ",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        FONT_LABEL,
                        COLOR_PRIMARY
                ),
                new EmptyBorder(15, 20, 15, 20)
        ));

        GridBagConstraints dc = new GridBagConstraints();
        dc.fill = GridBagConstraints.HORIZONTAL;
        dc.insets = new Insets(6, 5, 6, 5);
        dc.weightx = 1.0;

        // Details labels & placeholders
        dc.gridx = 0; dc.gridy = 0;
        panelDetails.add(createDetailLabel("Passenger Name:"), dc);
        dc.gridx = 1;
        valName = createValueLabel("-");
        panelDetails.add(valName, dc);

        dc.gridx = 0; dc.gridy = 1;
        panelDetails.add(createDetailLabel("Train Details:"), dc);
        dc.gridx = 1;
        valTrain = createValueLabel("-");
        panelDetails.add(valTrain, dc);

        dc.gridx = 0; dc.gridy = 2;
        panelDetails.add(createDetailLabel("Class Booked:"), dc);
        dc.gridx = 1;
        valClass = createValueLabel("-");
        panelDetails.add(valClass, dc);

        dc.gridx = 0; dc.gridy = 3;
        panelDetails.add(createDetailLabel("Journey Date:"), dc);
        dc.gridx = 1;
        valDate = createValueLabel("-");
        panelDetails.add(valDate, dc);

        dc.gridx = 0; dc.gridy = 4;
        panelDetails.add(createDetailLabel("Route:"), dc);
        dc.gridx = 1;
        valRoute = createValueLabel("-");
        panelDetails.add(valRoute, dc);

        panelCenter.add(panelDetails, BorderLayout.CENTER);

        // --- BOTTOM ACTION BUTTONS ---
        JPanel panelActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        panelActions.setBackground(COLOR_BG);

        btnBack = createStyledButton("Back to Dashboard", COLOR_TEXT_MUTED, COLOR_BORDER, COLOR_TEXT);
        btnBack.addActionListener(e -> goBack());
        panelActions.add(btnBack);

        btnCancelTicket = createStyledButton("Cancel Ticket", COLOR_DANGER, COLOR_DANGER_HOVER, Color.WHITE);
        btnCancelTicket.setEnabled(false); // Enable only when ticket is fetched
        btnCancelTicket.addActionListener(e -> handleCancellation());
        panelActions.add(btnCancelTicket);

        panelRoot.add(panelActions, BorderLayout.SOUTH);

        // PNR Input listener to disable cancel if they edit PNR text
        txtPnr.addActionListener(e -> handleFetch());
        btnFetch.addActionListener(e -> handleFetch());
    }

    private JLabel createDetailLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_TEXT);
        return label;
    }

    private JLabel createValueLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_VALUE);
        label.setForeground(COLOR_TEXT_MUTED);
        return label;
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
                if (button.isEnabled()) {
                    button.setBackground(hoverBackground);
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (button.isEnabled()) {
                    button.setBackground(background);
                }
            }
        });
        return button;
    }

    private void handleFetch() {
        String pnrInput = txtPnr.getText().trim();
        if (pnrInput.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a PNR number to fetch.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            currentReservation = reservationService.getReservation(pnrInput);
            
            // Populating UI
            valName.setText(currentReservation.getPassengerName());
            valTrain.setText(currentReservation.getTrainNumber() + " - " + currentReservation.getTrainName());
            valClass.setText(currentReservation.getClassType());
            valDate.setText(currentReservation.getJourneyDate());
            valRoute.setText(currentReservation.getSourceStation() + "  ➡  " + currentReservation.getDestinationStation());
            
            // Highlight text color since details are loaded
            valName.setForeground(COLOR_TEXT);
            valTrain.setForeground(COLOR_TEXT);
            valClass.setForeground(COLOR_TEXT);
            valDate.setForeground(COLOR_TEXT);
            valRoute.setForeground(COLOR_TEXT);
            
            btnCancelTicket.setEnabled(true);

        } catch (IllegalArgumentException ex) {
            resetDetails();
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Ticket Not Found",
                    JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            resetDetails();
            JOptionPane.showMessageDialog(this,
                    "Database Error: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void handleCancellation() {
        if (currentReservation == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel this reservation?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                boolean success = reservationService.cancelReservation(currentReservation.getPnr());
                if (success) {
                    JOptionPane.showMessageDialog(this,
                            "Reservation Cancelled Successfully.",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    resetDetails();
                    txtPnr.setText("");
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to cancel the reservation. Please try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error during cancellation: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private void resetDetails() {
        currentReservation = null;
        valName.setText("-");
        valTrain.setText("-");
        valClass.setText("-");
        valDate.setText("-");
        valRoute.setText("-");

        valName.setForeground(COLOR_TEXT_MUTED);
        valTrain.setForeground(COLOR_TEXT_MUTED);
        valClass.setForeground(COLOR_TEXT_MUTED);
        valDate.setForeground(COLOR_TEXT_MUTED);
        valRoute.setForeground(COLOR_TEXT_MUTED);

        btnCancelTicket.setEnabled(false);
    }

    private void goBack() {
        this.dispose();
        parentFrame.setVisible(true);
    }
}
