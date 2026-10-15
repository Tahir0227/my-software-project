package com.gui;

import com.entity.*;
import com.service.DatabaseService;
import com.gui.styles.ModernStyle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SimpleWorkingTechnicianDashboard extends JPanel {
    private ServiceCenterGUI parent;
    private Technician currentUser;
    
    public SimpleWorkingTechnicianDashboard(ServiceCenterGUI parent) {
        this.parent = parent;
        this.currentUser = null; // Will be set later
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(ModernStyle.WHITE);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ModernStyle.PRIMARY_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        String welcomeText = currentUser != null ? "Welcome, " + currentUser.getName() : "Welcome, Technician";
        JLabel titleLabel = ModernStyle.createModernLabel(welcomeText, ModernStyle.HEADER_FONT, ModernStyle.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JButton logoutButton = ModernStyle.createModernButton("Logout", ModernStyle.DANGER_RED);
        logoutButton.addActionListener(e -> parent.showLoginPanel());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(ModernStyle.WHITE);
        
        // Dashboard Tab
        tabbedPane.addTab("📊 Dashboard", createDashboardPanel());
        
        // My Jobs Tab
        tabbedPane.addTab("🔧 My Jobs", createJobsPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Stats cards
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBackground(ModernStyle.WHITE);
        
        JLabel totalJobsLabel = createStatCard("Total Jobs", "0", ModernStyle.PRIMARY_BLUE);
        JLabel completedJobsLabel = createStatCard("Completed Jobs", "0", ModernStyle.SECONDARY_GREEN);
        JLabel pendingJobsLabel = createStatCard("Pending Jobs", "0", ModernStyle.WARNING_ORANGE);
        JLabel availabilityLabel = createStatCard("Availability", "Available", ModernStyle.SECONDARY_GREEN);
        
        statsPanel.add(totalJobsLabel);
        statsPanel.add(completedJobsLabel);
        statsPanel.add(pendingJobsLabel);
        statsPanel.add(availabilityLabel);
        
        // Quick actions
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        actionsPanel.setBackground(ModernStyle.WHITE);
        
        JButton toggleAvailabilityButton = ModernStyle.createModernButton("Toggle Availability", ModernStyle.WARNING_ORANGE);
        JButton refreshButton = ModernStyle.createModernButton("Refresh Data", ModernStyle.PRIMARY_BLUE);
        
        toggleAvailabilityButton.addActionListener(e -> toggleAvailability());
        refreshButton.addActionListener(e -> refreshDashboardStats(totalJobsLabel, completedJobsLabel, pendingJobsLabel, availabilityLabel));
        
        actionsPanel.add(toggleAvailabilityButton);
        actionsPanel.add(refreshButton);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        panel.add(actionsPanel, BorderLayout.SOUTH);
        
        // Load initial data
        refreshDashboardStats(totalJobsLabel, completedJobsLabel, pendingJobsLabel, availabilityLabel);
        
        return panel;
    }
    
    private JPanel createJobsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton updateStatusButton = ModernStyle.createModernButton("Update Status", ModernStyle.WARNING_ORANGE);
        JButton completeJobButton = ModernStyle.createModernButton("Complete Job", ModernStyle.SECONDARY_GREEN);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(updateStatusButton);
        toolbar.add(completeJobButton);
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Customer", "Device", "Issue", "Status", "Created", "Priority"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        updateStatusButton.addActionListener(e -> updateSelectedRequestStatus());
        completeJobButton.addActionListener(e -> completeSelectedJob());
        refreshButton.addActionListener(e -> refreshJobsTable(model));
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(table), BorderLayout.CENTER);
        
        // Load initial data
        refreshJobsTable(model);
        
        return panel;
    }
    
    private JLabel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(ModernStyle.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ModernStyle.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        JLabel titleLabel = ModernStyle.createModernLabel(title, ModernStyle.TEXT_FONT, ModernStyle.MEDIUM_GRAY);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JLabel valueLabel = ModernStyle.createModernLabel(value, ModernStyle.HEADER_FONT, color);
        valueLabel.setHorizontalAlignment(JLabel.CENTER);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return new JLabel() {
            @Override
            public void setText(String text) {
                valueLabel.setText(text);
            }
        };
    }
    
    // Data refresh methods
    private void refreshDashboardStats(JLabel totalLabel, JLabel completedLabel, JLabel pendingLabel, JLabel availabilityLabel) {
        if (currentUser == null) return;
        
        try {
            // For now, show dummy data
            totalLabel.setText("8");
            completedLabel.setText("5");
            pendingLabel.setText("3");
            availabilityLabel.setText(currentUser.getisAvailable() ? "Available" : "Busy");
        } catch (Exception e) {
            System.err.println("Error refreshing dashboard stats: " + e.getMessage());
        }
    }
    
    private void refreshJobsTable(DefaultTableModel model) {
        if (currentUser == null) return;
        
        model.setRowCount(0);
        
        try {
            // For now, show dummy data
            model.addRow(new Object[]{"1", "Customer 1", "Laptop", "Screen not working", "In Progress", "2024-01-15", "High"});
            model.addRow(new Object[]{"2", "Customer 2", "Desktop", "Slow performance", "Pending", "2024-01-16", "Medium"});
            model.addRow(new Object[]{"3", "Customer 3", "Mobile", "Battery issue", "Completed", "2024-01-14", "Low"});
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading jobs: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Dialog methods
    private void toggleAvailability() {
        if (currentUser == null) return;
        
        currentUser.setAvailable(!currentUser.getisAvailable());
        
        JOptionPane.showMessageDialog(this, "Availability updated successfully!\nStatus: " + (currentUser.getisAvailable() ? "Available" : "Busy"), "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateSelectedRequestStatus() {
        JOptionPane.showMessageDialog(this, "Please select a job from the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
    }
    
    private void completeSelectedJob() {
        JOptionPane.showMessageDialog(this, "Please select a job from the table first.", "No Selection", JOptionPane.WARNING_MESSAGE);
    }
}
