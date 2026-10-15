package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.RoundRectangle2D;

import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;

public class LoginPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private ServiceCenterGUI parent;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel statusLabel;
    
    public LoginPanel(ServiceCenterGUI parent) {
        this.parent = parent;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setBackground(new Color(240, 248, 255));
        setLayout(new BorderLayout());
        
        // Create components
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        roleComboBox = new JComboBox<>(new String[]{"Admin", "Technician", "Customer"});
        loginButton = new JButton("LOGIN");
        registerButton = new JButton("REGISTER CUSTOMER");
        statusLabel = new JLabel("", JLabel.CENTER);
        
        // Style components
        styleComponents();
    }
    
    private void styleComponents() {
        Font labelFont = new Font("Segoe UI", Font.BOLD, 14);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);
        
        // Style text fields
        styleTextField(usernameField, "Username");
        styleTextField(passwordField, "Password");
        
        // Style combo box
        roleComboBox.setFont(fieldFont);
        roleComboBox.setBackground(Color.WHITE);
        roleComboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Style buttons
        styleButton(loginButton, new Color(46, 204, 113), Color.WHITE);
        styleButton(registerButton, new Color(52, 152, 219), Color.WHITE);
        
        // Style status label
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(231, 76, 60));
    }
    
    private void styleTextField(JTextField field, String placeholder) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setBackground(Color.WHITE);
        
        if (field instanceof JPasswordField) {
            ((JPasswordField) field).setEchoChar('•');
        }
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 24));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effects
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }
    
    private void setupLayout() {
        // Create header panel
        JPanel headerPanel = createHeaderPanel();
        
        // Create login form panel
        JPanel loginFormPanel = createLoginFormPanel();
        
        // Create footer panel
        JPanel footerPanel = createFooterPanel();
        
        // Add panels to main panel
        add(headerPanel, BorderLayout.NORTH);
        add(loginFormPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        
        // Title
        JLabel titleLabel = new JLabel("SERVICE CENTER MANAGEMENT SYSTEM", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        // Subtitle
        JLabel subtitleLabel = new JLabel("Professional Service Management Solution", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        headerPanel.add(titlePanel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createLoginFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Create form container with rounded background
        JPanel formContainer = new JPanel(new GridBagLayout());
        formContainer.setBackground(Color.WHITE);
        formContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        // Add shadow effect
        formContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(8, 8, 8, 8);
        
        // Title
        JLabel formTitle = new JLabel("User Login");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        formTitle.setForeground(new Color(41, 128, 185));
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formGbc.anchor = GridBagConstraints.CENTER;
        formContainer.add(formTitle, formGbc);
        
        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formGbc.gridx = 0; formGbc.gridy = 1; formGbc.gridwidth = 1;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(usernameLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 1;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(usernameField, formGbc);
        
        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formGbc.gridx = 0; formGbc.gridy = 2; formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(passwordLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 2;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(passwordField, formGbc);
        
        // Role
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formGbc.gridx = 0; formGbc.gridy = 3; formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(roleLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 3;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(roleComboBox, formGbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        
        formGbc.gridx = 0; formGbc.gridy = 4; formGbc.gridwidth = 2;
        formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.CENTER;
        formContainer.add(buttonPanel, formGbc);
        
        // Add form container to main form panel
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(formContainer, gbc);
        
        return formPanel;
    }
    
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(52, 73, 94));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Status label
        footerPanel.add(statusLabel, BorderLayout.CENTER);
        
        // Copyright
        JLabel copyrightLabel = new JLabel("© 2024 Service Center Management System", JLabel.RIGHT);
        copyrightLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        copyrightLabel.setForeground(new Color(200, 200, 200));
        footerPanel.add(copyrightLabel, BorderLayout.EAST);
        
        return footerPanel;
    }
    
    private void setupEventHandlers() {
        // Login button action
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
            }
        });
        
        // Register button action
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showRegistrationDialog();
            }
        });
        
        // Enter key support
        KeyAdapter enterKeyAdapter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    performLogin();
                }
            }
        };
        
        usernameField.addKeyListener(enterKeyAdapter);
        passwordField.addKeyListener(enterKeyAdapter);
        roleComboBox.addKeyListener(enterKeyAdapter);
    }
    
    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String selectedRole = (String) roleComboBox.getSelectedItem();
        
        if (username.isEmpty() || password.isEmpty()) {
            showStatus("Please enter both username and password", true);
            return;
        }
        
        // Show loading
        loginButton.setText("LOGGING IN...");
        loginButton.setEnabled(false);
        statusLabel.setText("Authenticating...");
        
        // Perform login in background thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Create a mock scanner for the login method
                java.util.Scanner sc = new java.util.Scanner(System.in);
                // We'll need to modify the Menu.login method to work with GUI
                // For now, let's create a simple authentication
                AuthResult auth = authenticateUser(username, password, selectedRole);
                
                if (auth != null) {
                    showStatus("Login successful! Welcome, " + auth.role.toUpperCase(), false);
                    navigateToDashboard(auth);
                } else {
                    showStatus("Login failed. Invalid credentials.", true);
                }
            } catch (Exception ex) {
                showStatus("Login error: " + ex.getMessage(), true);
            } finally {
                loginButton.setText("LOGIN");
                loginButton.setEnabled(true);
            }
        });
    }
    
    private AuthResult authenticateUser(String username, String password, String role) {
        // Use the proper authentication from GUIBackendIntegration
        return com.gui.GUIBackendIntegration.authenticateUser(username, password, role);
    }
    
    private void navigateToDashboard(AuthResult auth) {
        switch (auth.role.toLowerCase()) {
            case "admin":
                parent.showAdminDashboard(auth);
                break;
            case "technician":
                parent.showTechnicianDashboard(auth);
                break;
            case "customer":
                parent.showCustomerDashboard(auth);
                break;
        }
    }
    
    private void showRegistrationDialog() {
        CustomerRegistrationDialog dialog = new CustomerRegistrationDialog(parent);
        dialog.setVisible(true);
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? new Color(231, 76, 60) : new Color(46, 204, 113));
        
        // Clear status after 3 seconds
        Timer timer = new Timer(3000, e -> statusLabel.setText(""));
        timer.setRepeats(false);
        timer.start();
    }
    
    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        roleComboBox.setSelectedIndex(0);
        statusLabel.setText("");
    }
}
