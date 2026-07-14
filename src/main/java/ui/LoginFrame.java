package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Modern Swing login frame for user authentication.
 */
public class LoginFrame extends JFrame {
    
    // UI Style Constants
    private static final Color COLOR_BG = new Color(248, 250, 252);       // Slate 50
    private static final Color COLOR_CARD = new Color(255, 255, 255);     // White
    private static final Color COLOR_PRIMARY = new Color(37, 99, 235);    // Blue 600
    private static final Color COLOR_PRIMARY_HOVER = new Color(29, 78, 216); // Blue 700
    private static final Color COLOR_TEXT = new Color(15, 23, 42);        // Slate 900
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139); // Slate 500
    private static final Color COLOR_BORDER = new Color(226, 232, 240);    // Slate 200
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_TEXT = new Font("Segoe UI", Font.PLAIN, 14);

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnExit;

    public LoginFrame() {
        super("Online Reservation System - Login");
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(400, 350);
        setLocationRelativeTo(null); // Center window
        
        // Root Panel
        JPanel panelRoot = new JPanel(new GridBagLayout());
        panelRoot.setBackground(COLOR_BG);
        add(panelRoot);

        // Login Card Panel
        JPanel panelCard = new JPanel(new GridBagLayout());
        panelCard.setBackground(COLOR_CARD);
        panelCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(25, 30, 25, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        panelRoot.add(panelCard, gbc);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(8, 0, 8, 0);
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        // Title Label
        JLabel lblTitle = new JLabel("Online Reservation System", JLabel.CENTER);
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(COLOR_PRIMARY);
        panelCard.add(lblTitle, c);

        c.gridy++;
        c.insets = new Insets(0, 0, 15, 0);
        JLabel lblSubtitle = new JLabel("Sign in to your administrator account", JLabel.CENTER);
        lblSubtitle.setFont(FONT_TEXT);
        lblSubtitle.setForeground(COLOR_TEXT_MUTED);
        panelCard.add(lblSubtitle, c);

        // Username Label & Textfield
        c.gridy++;
        c.gridwidth = 2;
        c.insets = new Insets(5, 0, 2, 0);
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(FONT_LABEL);
        lblUsername.setForeground(COLOR_TEXT);
        panelCard.add(lblUsername, c);

        c.gridy++;
        txtUsername = new JTextField(20);
        txtUsername.setFont(FONT_TEXT);
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)
        ));
        panelCard.add(txtUsername, c);

        // Password Label & Field
        c.gridy++;
        c.insets = new Insets(10, 0, 2, 0);
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(FONT_LABEL);
        lblPassword.setForeground(COLOR_TEXT);
        panelCard.add(lblPassword, c);

        c.gridy++;
        txtPassword = new JPasswordField(20);
        txtPassword.setFont(FONT_TEXT);
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)
        ));
        panelCard.add(txtPassword, c);

        // Buttons Panel
        c.gridy++;
        c.insets = new Insets(20, 0, 0, 0);
        c.gridwidth = 1;
        c.weightx = 0.5;
        
        btnLogin = new JButton("Login");
        btnLogin.setFont(FONT_LABEL);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(COLOR_PRIMARY);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_PRIMARY, 1, true),
                new EmptyBorder(8, 15, 8, 15)
        ));
        // Simple hover effect
        btnLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(COLOR_PRIMARY_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogin.setBackground(COLOR_PRIMARY);
            }
        });
        c.gridx = 0;
        c.insets = new Insets(20, 0, 0, 5);
        panelCard.add(btnLogin, c);

        btnExit = new JButton("Exit");
        btnExit.setFont(FONT_LABEL);
        btnExit.setForeground(COLOR_TEXT_MUTED);
        btnExit.setBackground(COLOR_CARD);
        btnExit.setFocusPainted(false);
        btnExit.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER, 1, true),
                new EmptyBorder(8, 15, 8, 15)
        ));
        btnExit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnExit.setBackground(COLOR_BORDER);
                btnExit.setForeground(COLOR_TEXT);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnExit.setBackground(COLOR_CARD);
                btnExit.setForeground(COLOR_TEXT_MUTED);
            }
        });
        c.gridx = 1;
        c.insets = new Insets(20, 5, 0, 0);
        panelCard.add(btnExit, c);

        // Action Listeners
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });

        btnExit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Press Enter to Login
        txtUsername.addActionListener(e -> txtPassword.requestFocusInWindow());
        txtPassword.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if ("admin".equals(username) && "admin123".equals(password)) {
            // Success
            this.dispose(); // Close login window
            SwingUtilities.invokeLater(() -> {
                DashboardFrame dashboard = new DashboardFrame();
                dashboard.setVisible(true);
            });
        } else {
            // Fail
            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocusInWindow();
        }
    }
}
