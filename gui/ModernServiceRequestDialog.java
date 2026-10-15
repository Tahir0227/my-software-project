package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Pattern;

import com.entity.*;
import com.gui.styles.ModernStyle;
import com.service.DatabaseService;
import com.service.Service_Request;

public class ModernServiceRequestDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    
    private JTextArea issueDescriptionArea;
    private JComboBox<String> priorityComboBox;
    private JComboBox<String> categoryComboBox;
    private JButton submitButton;
    private JButton cancelButton;
    private JLabel statusLabel;
    
    private int customerId;
    
    public ModernServiceRequestDialog(Frame parent, int customerId) {
        super(parent, "New Service Request", true);
        this.customerId = customerId;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(600, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        // Apply modern styling
        getContentPane().setBackground(ModernStyle.LIGHT_GRAY);
    }
    
    private void initializeComponents() {
        // Create components with modern styling
        issueDescriptionArea = ModernStyle.createModernTextArea(6, 30);
        priorityComboBox = ModernStyle.createModernComboBox(new String[]{"Low", "Medium", "High", "Urgent"});
        categoryComboBox = ModernStyle.createModernComboBox(new String[]{"Hardware", "Software", "Network", "General", "Other"});
        submitButton = ModernStyle.createModernButton("SUBMIT REQUEST", ModernStyle.SECONDARY_GREEN);
        cancelButton = ModernStyle.createModernButton("CANCEL", ModernStyle.MEDIUM_GRAY);
        statusLabel = ModernStyle.createModernLabel("", ModernStyle.TEXT_FONT, ModernStyle.DANGER_RED);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = ModernStyle.createHeaderPanel(
            "New Service Request",
            "Describe your service requirement in detail"
        );
        
        // Form panel
        JPanel formPanel = createFormPanel();
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(ModernStyle.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        buttonPanel.add(submitButton);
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
        
        // Issue Description
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel issueLabel = ModernStyle.createModernLabel("Issue Description:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(issueLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        formPanel.add(ModernStyle.createModernScrollPane(issueDescriptionArea), gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0; gbc.weighty = 0;
        JLabel categoryLabel = ModernStyle.createModernLabel("Category:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(categoryLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(categoryComboBox, gbc);
        
        // Priority
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        JLabel priorityLabel = ModernStyle.createModernLabel("Priority:", ModernStyle.LABEL_FONT, ModernStyle.DARK_GRAY);
        formPanel.add(priorityLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(priorityComboBox, gbc);
        
        return formPanel;
    }
    
    private void setupEventHandlers() {
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSubmission();
            }
        });
        
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void performSubmission() {
        String issueDescription = issueDescriptionArea.getText().trim();
        String category = (String) categoryComboBox.getSelectedItem();
        String priority = (String) priorityComboBox.getSelectedItem();
        
        if (!validateInput(issueDescription)) {
            return;
        }
        
        // Show loading
        submitButton.setText("SUBMITTING...");
        submitButton.setEnabled(false);
        statusLabel.setText("Submitting request...");
        
        // Perform submission in background thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Create service request object
                Service_Request serviceRequest = new Service_Request();
                serviceRequest.setCustomerID(customerId);
                serviceRequest.setIssueDescription(
                    issueDescription + " [Category: " + category + ", Priority: " + priority + "]"
                );
                serviceRequest.setStatus("Pending");
                
                // Submit request using DatabaseService
                boolean success = DatabaseService.createServiceRequest(serviceRequest);
                
                if (success) {
                    showStatus("Service request submitted successfully!", false);
                    // Clear form
                    clearFields();
                    // Close dialog after a delay
                    Timer timer = new Timer(3000, e -> dispose());
                    timer.setRepeats(false);
                    timer.start();
                } else {
                    showStatus("Failed to submit request. Please try again.", true);
                }
            } catch (Exception ex) {
                showStatus("Submission error: " + ex.getMessage(), true);
            } finally {
                submitButton.setText("SUBMIT REQUEST");
                submitButton.setEnabled(true);
            }
        });
    }
    
    private boolean validateInput(String issueDescription) {
        if (issueDescription.isEmpty()) {
            showStatus("Please describe the issue", true);
            return false;
        }
        
        if (issueDescription.length() < 10) {
            showStatus("Please provide a more detailed description (at least 10 characters)", true);
            return false;
        }
        
        if (issueDescription.length() > 500) {
            showStatus("Description is too long (maximum 500 characters)", true);
            return false;
        }
        
        return true;
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? ModernStyle.DANGER_RED : ModernStyle.SUCCESS_GREEN);
    }
    
    private void clearFields() {
        issueDescriptionArea.setText("");
        categoryComboBox.setSelectedIndex(0);
        priorityComboBox.setSelectedIndex(0);
        statusLabel.setText("");
    }
}
