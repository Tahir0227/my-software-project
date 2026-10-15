package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Pattern;

import com.entity.Customer;
import com.gui.styles.ModernStyle;
import com.service.DatabaseService;

public class ModernCustomerRegistrationDialog extends JDialog {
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
    
    public ModernCustomerRegistrationDialog(Frame parent) {
        super(parent, "Customer Registration", true);
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(600, 700);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        // Apply modern styling
        getContentPane().setBackground(ModernStyle.LIGHT_GRAY);
    }
    
    private void initializeComponents() {
        // Create components with modern styling
        usernameField = ModernStyle.createModernTextField("Enter username");
        passwordField = ModernStyle.createModernPasswordField();
        confirmPasswordField = ModernStyle.createModernPasswordField();
        nameField = ModernStyle.createModernTextField("Enter full name");
        addressField = ModernStyle.createModernTextField("Enter address");
        cityField = ModernStyle.createModernTextField("Enter city");
        emailField = ModernStyle.createModernTextField("Enter email address");
        phoneField = ModernStyle.createModernTextField("Enter phone number");
        registerButton = ModernStyle.createModernButton("REGISTER", ModernStyle.SECONDARY_GREEN);
        cancelButton = ModernStyle.createModernButton("CANCEL", ModernStyle.MEDIUM_GRAY);
        statusLabel = ModernStyle.createModernLabel("", ModernStyle.TEXT_FONT, ModernStyle.DANGER_RED);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = ModernStyle.createHeaderPanel(
            "Customer Registration",
            "Create your account to access our services"
        );
        
        // Form panel
        JPanel formPanel = createFormPanel();
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(ModernStyle.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(ModernStyle.WHITE);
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
        formPanel.setBackground(ModernStyle.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Username
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel usernameLabel = ModernStyle.createModernLabel("Username:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        JLabel passwordLabel = ModernStyle.createModernLabel("Password:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(passwordField, gbc);
        
        // Confirm Password
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        JLabel confirmPasswordLabel = ModernStyle.createModernLabel("Confirm Password:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(confirmPasswordLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(confirmPasswordField, gbc);
        
        // Name
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        JLabel nameLabel = ModernStyle.createModernLabel("Full Name:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(nameLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 3; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(nameField, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        JLabel addressLabel = ModernStyle.createModernLabel("Address:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(addressLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 4; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(addressField, gbc);
        
        // City
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE;
        JLabel cityLabel = ModernStyle.createModernLabel("City:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(cityLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 5; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(cityField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 6; gbc.fill = GridBagConstraints.NONE;
        JLabel emailLabel = ModernStyle.createModernLabel("Email:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(emailLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 6; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 7; gbc.fill = GridBagConstraints.NONE;
        JLabel phoneLabel = ModernStyle.createModernLabel("Phone Number:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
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
                customer.setUserName(getFieldText(usernameField));
                customer.setPassword(new String(passwordField.getPassword()));
                customer.setName(getFieldText(nameField));
                customer.setAddress(getFieldText(addressField));
                customer.setCity(getFieldText(cityField));
                customer.setEmail(getFieldText(emailField));
                customer.setPhoneNo(getFieldText(phoneField));
                
                // Register customer using DatabaseService
                boolean success = DatabaseService.addCustomer(customer);
                
                if (success) {
                    showStatus("Registration successful! You can now login.", false);
                    // Clear form
                    clearFields();
                    // Close dialog after a delay
                    Timer timer = new Timer(2000, e -> dispose());
                    timer.setRepeats(false);
                    timer.start();
                } else {
                    showStatus("Registration failed. Username might already exist.", true);
                }
            } catch (Exception ex) {
                showStatus("Registration error: " + ex.getMessage(), true);
            } finally {
                registerButton.setText("REGISTER");
                registerButton.setEnabled(true);
            }
        });
    }
    
    private String getFieldText(JTextField field) {
        String text = field.getText().trim();
        // Check if it's a placeholder
        if (text.equals("Enter username") || text.equals("Enter full name") || 
            text.equals("Enter address") || text.equals("Enter city") || 
            text.equals("Enter email address") || text.equals("Enter phone number")) {
            return "";
        }
        return text;
    }
    
    private boolean validateInput() {
        String username = getFieldText(usernameField);
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String name = getFieldText(nameField);
        String address = getFieldText(addressField);
        String city = getFieldText(cityField);
        String email = getFieldText(emailField);
        String phone = getFieldText(phoneField);
        
        if (username.isEmpty() || password.isEmpty() || name.isEmpty() || 
            address.isEmpty() || city.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            showStatus("Please fill in all fields", true);
            return false;
        }
        
        if (username.length() < 3) {
            showStatus("Username must be at least 3 characters long", true);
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
        
        if (!isValidPhone(phone)) {
            showStatus("Please enter a valid phone number", true);
            return false;
        }
        
        return true;
    }
    
    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }
    
    private boolean isValidPhone(String phone) {
        String phoneRegex = "^[0-9]{10}$|^[0-9]{3}-[0-9]{3}-[0-9]{4}$|^[0-9]{3}\\.[0-9]{3}\\.[0-9]{4}$";
        Pattern pattern = Pattern.compile(phoneRegex);
        return pattern.matcher(phone.replaceAll("\\s", "")).matches();
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? ModernStyle.DANGER_RED : ModernStyle.SUCCESS_GREEN);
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

