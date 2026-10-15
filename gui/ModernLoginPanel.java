package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Map;

import com.gui.styles.ModernStyle;
import com.menudrive.Menu.AuthResult;
import com.service.DatabaseService;

public class ModernLoginPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private ServiceCenterGUI parent;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton loginButton;
    private JButton registerButton;
    private JLabel statusLabel;
    
    public ModernLoginPanel(ServiceCenterGUI parent) {
        this.parent = parent;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setBackground(ModernStyle.LIGHT_GRAY);
        setLayout(new BorderLayout());
        
        // Create components with modern styling
        usernameField = ModernStyle.createModernTextField("Enter username");
        passwordField = ModernStyle.createModernPasswordField();
        roleComboBox = ModernStyle.createModernComboBox(new String[]{"Admin", "Technician", "Customer"});
        loginButton = ModernStyle.createModernButton("LOGIN", ModernStyle.PRIMARY_BLUE);
        registerButton = ModernStyle.createModernButton("REGISTER CUSTOMER", ModernStyle.SECONDARY_GREEN);
        statusLabel = ModernStyle.createModernLabel("", ModernStyle.TEXT_FONT, ModernStyle.DANGER_RED);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
    }
    
    private void setupLayout() {
        // Create header panel
        JPanel headerPanel = ModernStyle.createHeaderPanel(
            "SERVICE CENTER MANAGEMENT SYSTEM",
            "Professional Service Management Solution"
        );
        
        // Create login form panel
        JPanel loginFormPanel = createLoginFormPanel();
        
        // Create footer panel
        JPanel footerPanel = ModernStyle.createFooterPanel();
        footerPanel.add(statusLabel, BorderLayout.CENTER);
        
        // Add panels to main panel
        add(headerPanel, BorderLayout.NORTH);
        add(loginFormPanel, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createLoginFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(ModernStyle.LIGHT_GRAY);
        formPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        
        // Create form container with modern card styling
        JPanel formContainer = ModernStyle.createCardPanel();
        formContainer.setLayout(new GridBagLayout());
        formContainer.setPreferredSize(new Dimension(400, 500));
        
        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.insets = new Insets(10, 10, 10, 10);
        
        // Title
        JLabel formTitle = ModernStyle.createModernLabel("User Authentication", ModernStyle.SUBHEADER_FONT, ModernStyle.PRIMARY_BLUE);
        formGbc.gridx = 0; formGbc.gridy = 0; formGbc.gridwidth = 2;
        formGbc.anchor = GridBagConstraints.CENTER;
        formContainer.add(formTitle, formGbc);
        
        // Add some spacing
        formGbc.gridy = 1;
        formContainer.add(Box.createVerticalStrut(20), formGbc);
        
        // Username
        JLabel usernameLabel = ModernStyle.createModernLabel("Username:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formGbc.gridx = 0; formGbc.gridy = 2; formGbc.gridwidth = 1;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(usernameLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 2;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(usernameField, formGbc);
        
        // Password
        JLabel passwordLabel = ModernStyle.createModernLabel("Password:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formGbc.gridx = 0; formGbc.gridy = 3; formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(passwordLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 3;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(passwordField, formGbc);
        
        // Role
        JLabel roleLabel = ModernStyle.createModernLabel("Role:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formGbc.gridx = 0; formGbc.gridy = 4; formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.WEST;
        formContainer.add(roleLabel, formGbc);
        
        formGbc.gridx = 1; formGbc.gridy = 4;
        formGbc.fill = GridBagConstraints.HORIZONTAL;
        formContainer.add(roleComboBox, formGbc);
        
        // Add some spacing
        formGbc.gridy = 5;
        formContainer.add(Box.createVerticalStrut(20), formGbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        
        formGbc.gridx = 0; formGbc.gridy = 6; formGbc.gridwidth = 2;
        formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.CENTER;
        formContainer.add(buttonPanel, formGbc);
        
        // Add form container to main form panel
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(formContainer, gbc);
        
        return formPanel;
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
        loginButton.setText("AUTHENTICATING...");
        loginButton.setEnabled(false);
        statusLabel.setText("Authenticating user...");
        
        // Perform login in background thread
        SwingUtilities.invokeLater(() -> {
            try {
                Map<String, Object> authResult = DatabaseService.authenticateUser(username, password, selectedRole);
                
                if ((Boolean) authResult.get("success")) {
                    showStatus("Login successful! Welcome, " + selectedRole.toUpperCase(), false);
                    
                    // Create AuthResult object for compatibility
                    AuthResult auth = new AuthResult(
                        (String) authResult.get("role"),
                        (Integer) authResult.get("userId"),
                        (String) authResult.get("username")
                    );
                    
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
        ModernCustomerRegistrationDialog dialog = new ModernCustomerRegistrationDialog(parent);
        dialog.setVisible(true);
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? ModernStyle.DANGER_RED : ModernStyle.SUCCESS_GREEN);
        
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
