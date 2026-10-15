package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.entity.Customer;
import com.menudrive.Menu;

public class CustomerRegistrationDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField nameField;
    private JTextField addressField;
    private JTextField cityField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton registerButton;
    private JButton cancelButton;
    private JLabel statusLabel;
    
    public CustomerRegistrationDialog(Frame parent) {
        super(parent, "Customer Registration", true);
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(500, 600);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
    
    private void initializeComponents() {
        setBackground(Color.WHITE);
        
        // Create components
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        confirmPasswordField = new JPasswordField(20);
        nameField = new JTextField(20);
        addressField = new JTextField(20);
        cityField = new JTextField(20);
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        registerButton = new JButton("REGISTER");
        cancelButton = new JButton("CANCEL");
        statusLabel = new JLabel("", JLabel.CENTER);
        
        // Style components
        styleComponents();
    }
    
    private void styleComponents() {
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 12);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 12);
        
        // Style text fields
        JTextField[] fields = {usernameField, passwordField, confirmPasswordField, 
                              nameField, addressField, cityField, emailField, phoneField};
        
        for (JTextField field : fields) {
            field.setFont(fieldFont);
            field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
            field.setBackground(Color.WHITE);
        }
        
        // Style password fields
        passwordField.setEchoChar('•');
        confirmPasswordField.setEchoChar('•');
        
        // Style buttons
        styleButton(registerButton, new Color(46, 204, 113), Color.WHITE);
        styleButton(cancelButton, new Color(149, 165, 166), Color.WHITE);
        
        // Style status label
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(231, 76, 60));
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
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
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JLabel titleLabel = new JLabel("Customer Registration", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Form panel
        JPanel formPanel = createFormPanel();
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(Color.WHITE);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        statusPanel.add(statusLabel, BorderLayout.CENTER);
        
        // Add panels
        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        add(statusPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        Font labelFont = new Font("Segoe UI", Font.BOLD, 12);
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(labelFont);
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(labelFont);
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(passwordField, gbc);
        
        // Confirm Password
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        JLabel confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(labelFont);
        formPanel.add(confirmPasswordLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(confirmPasswordField, gbc);
        
        // Name
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(labelFont);
        formPanel.add(nameLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(nameField, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(labelFont);
        formPanel.add(addressLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(addressField, gbc);
        
        // City
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE;
        JLabel cityLabel = new JLabel("City:");
        cityLabel.setFont(labelFont);
        formPanel.add(cityLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 5; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(cityField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 6; gbc.fill = GridBagConstraints.NONE;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        formPanel.add(emailLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 6; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 7; gbc.fill = GridBagConstraints.NONE;
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(labelFont);
        formPanel.add(phoneLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 7; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(phoneField, gbc);
        
        return formPanel;
    }
    
    private void setupEventHandlers() {
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performRegistration();
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void performRegistration() {
        // Validate input
        if (!validateInput()) {
            return;
        }
        
        // Show loading
        registerButton.setText("REGISTERING...");
        registerButton.setEnabled(false);
        statusLabel.setText("Creating account...");
        
        // Perform registration in background thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Create customer object
                Customer customer = new Customer();
                customer.setUserName(usernameField.getText().trim());
                customer.setPassword(new String(passwordField.getPassword()));
                customer.setName(nameField.getText().trim());
                customer.setAddress(addressField.getText().trim());
                customer.setCity(cityField.getText().trim());
                customer.setEmail(emailField.getText().trim());
                customer.setPhoneNo(phoneField.getText().trim());
                
                // Register customer (this would integrate with your existing Menu.addCustomer method)
                boolean success = registerCustomer(customer);
                
                if (success) {
                    showStatus("Registration successful! You can now login.", false);
                    // Clear form
                    clearFields();
                    // Close dialog after a delay
                    Timer timer = new Timer(2000, e -> dispose());
                    timer.setRepeats(false);
                    timer.start();
                } else {
                    showStatus("Registration failed. Please try again.", true);
                }
            } catch (Exception ex) {
                showStatus("Registration error: " + ex.getMessage(), true);
            } finally {
                registerButton.setText("REGISTER");
                registerButton.setEnabled(true);
            }
        });
    }
    
    private boolean validateInput() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String name = nameField.getText().trim();
        String address = addressField.getText().trim();
        String city = cityField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty() || name.isEmpty() || 
            address.isEmpty() || city.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showStatus("Please fill in all fields", true);
            return false;
        }
        
        if (!password.equals(confirmPassword)) {
            showStatus("Passwords do not match", true);
            return false;
        }
        
        if (password.length() < 6) {
            showStatus("Password must be at least 6 characters long", true);
            return false;
        }
        
        if (!isValidEmail(email)) {
            showStatus("Please enter a valid email address", true);
            return false;
        }
        
        return true;
    }
    
    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
    
    private boolean registerCustomer(Customer customer) {
        // Use the proper registration from GUIBackendIntegration
        return com.gui.GUIBackendIntegration.registerCustomer(customer);
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? new Color(231, 76, 60) : new Color(46, 204, 113));
    }
    
    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");
        nameField.setText("");
        addressField.setText("");
        cityField.setText("");
        emailField.setText("");
        phoneField.setText("");
        statusLabel.setText("");
    }
}
