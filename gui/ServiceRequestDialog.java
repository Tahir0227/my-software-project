package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.entity.Date;
import com.service.Service_Request;

public class ServiceRequestDialog extends JDialog {
    private static final long serialVersionUID = 1L;
    
    private JTextArea issueDescriptionArea;
    private JComboBox<String> priorityComboBox;
    private JComboBox<String> categoryComboBox;
    private JButton submitButton;
    private JButton cancelButton;
    private JLabel statusLabel;
    
    private int customerId;
    
    public ServiceRequestDialog(Frame parent, int customerId) {
        super(parent, "New Service Request", true);
        this.customerId = customerId;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setSize(500, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
    
    private void initializeComponents() {
        setBackground(Color.WHITE);
        
        // Create components
        issueDescriptionArea = new JTextArea(8, 30);
        priorityComboBox = new JComboBox<>(new String[]{"Low", "Medium", "High", "Urgent"});
        categoryComboBox = new JComboBox<>(new String[]{"Hardware", "Software", "Network", "General", "Other"});
        submitButton = new JButton("SUBMIT REQUEST");
        cancelButton = new JButton("CANCEL");
        statusLabel = new JLabel("", JLabel.CENTER);
        
        // Style components
        styleComponents();
    }
    
    private void styleComponents() {
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 12);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 12);
        
        // Style text area
        issueDescriptionArea.setFont(fieldFont);
        issueDescriptionArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        issueDescriptionArea.setBackground(Color.WHITE);
        issueDescriptionArea.setLineWrap(true);
        issueDescriptionArea.setWrapStyleWord(true);
        
        // Style combo boxes
        priorityComboBox.setFont(fieldFont);
        priorityComboBox.setBackground(Color.WHITE);
        priorityComboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        categoryComboBox.setFont(fieldFont);
        categoryComboBox.setBackground(Color.WHITE);
        categoryComboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        
        // Style buttons
        styleButton(submitButton, new Color(46, 204, 113), Color.WHITE);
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
        
        JLabel titleLabel = new JLabel("New Service Request", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Form panel
        JPanel formPanel = createFormPanel();
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        buttonPanel.add(submitButton);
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
        
        // Issue Description
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel issueLabel = new JLabel("Issue Description:");
        issueLabel.setFont(labelFont);
        formPanel.add(issueLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        formPanel.add(new JScrollPane(issueDescriptionArea), gbc);
        
        // Category
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0; gbc.weighty = 0;
        JLabel categoryLabel = new JLabel("Category:");
        categoryLabel.setFont(labelFont);
        formPanel.add(categoryLabel, gbc);
        
        gbc.gridx = 1; gbc.gridy = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(categoryComboBox, gbc);
        
        // Priority
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        JLabel priorityLabel = new JLabel("Priority:");
        priorityLabel.setFont(labelFont);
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
        
        if (issueDescription.isEmpty()) {
            showStatus("Please describe the issue", true);
            return;
        }
        
        if (issueDescription.length() < 10) {
            showStatus("Please provide a more detailed description (at least 10 characters)", true);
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
                serviceRequest.setIssueDescription(issueDescription + " [Category: " + category + ", Priority: " + priority + "]");
                serviceRequest.setStatus("Pending");
                serviceRequest.setRequestDate(new java.sql.Date(System.currentTimeMillis()));
                
                // Submit request (this would integrate with your existing Menu.addRequest method)
                boolean success = submitServiceRequest(serviceRequest);
                
                if (success) {
                    showStatus("Service request submitted successfully! Request ID: " + serviceRequest.getRequestId(), false);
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
    
    private boolean submitServiceRequest(Service_Request serviceRequest) {
        // Use the proper service request creation from GUIBackendIntegration
        return com.gui.GUIBackendIntegration.createServiceRequest(
            serviceRequest.getCustomerID(), 
            serviceRequest.getIssueDescription()
        );
    }
    
    private void showStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? new Color(231, 76, 60) : new Color(46, 204, 113));
    }
    
    private void clearFields() {
        issueDescriptionArea.setText("");
        categoryComboBox.setSelectedIndex(0);
        priorityComboBox.setSelectedIndex(0);
        statusLabel.setText("");
    }
}
