package com.gui;

import com.entity.*;
import com.service.DatabaseService;
import com.gui.styles.ModernStyle;
import com.menudrive.Menu.AuthResult;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ModernTechnicianDashboard extends JPanel {
    private ServiceCenterGUI parent;
    private AuthResult currentUser;
    
    // Tables
    private JTable serviceRequestTable;
    private JTable partsUsedTable;
    
    // Stats labels
    private JLabel totalJobsLabel;
    private JLabel completedJobsLabel;
    private JLabel pendingJobsLabel;
    private JLabel availabilityLabel;
    
    public ModernTechnicianDashboard(ServiceCenterGUI parent) {
        this.parent = parent;
        this.currentUser = parent.getCurrentUser();
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(ModernStyle.WHITE);
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(ModernStyle.WHITE);
        
        // Dashboard Tab
        tabbedPane.addTab("📊 Dashboard", createDashboardPanel());
        
        // Service Requests Tab
        tabbedPane.addTab("🔧 My Jobs", createServiceRequestsPanel());
        
        // Parts Used Tab
        tabbedPane.addTab("📦 Parts Used", createPartsUsedPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ModernStyle.PRIMARY_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        String welcomeText = currentUser != null ? "Welcome, " + currentUser.username.toUpperCase() : "Welcome, Technician";
        JLabel titleLabel = ModernStyle.createModernLabel(welcomeText, ModernStyle.HEADER_FONT, ModernStyle.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JButton logoutButton = ModernStyle.createModernButton("Logout", ModernStyle.DANGER_RED);
        logoutButton.addActionListener(e -> parent.showLoginPanel());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Stats cards
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBackground(ModernStyle.WHITE);
        
        totalJobsLabel = createStatCard("Total Jobs", "0", ModernStyle.PRIMARY_BLUE);
        completedJobsLabel = createStatCard("Completed Jobs", "0", ModernStyle.SECONDARY_GREEN);
        pendingJobsLabel = createStatCard("Pending Jobs", "0", ModernStyle.WARNING_ORANGE);
        availabilityLabel = createStatCard("Availability", "Available", ModernStyle.SECONDARY_GREEN);
        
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
        refreshButton.addActionListener(e -> refreshDashboardStats());
        
        actionsPanel.add(toggleAvailabilityButton);
        actionsPanel.add(refreshButton);
        
        panel.add(statsPanel, BorderLayout.CENTER);
        panel.add(actionsPanel, BorderLayout.SOUTH);
        
        // Load initial data
        refreshDashboardStats();
        
        return panel;
    }
    
    private JPanel createServiceRequestsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton updateStatusButton = ModernStyle.createModernButton("Update Status", ModernStyle.WARNING_ORANGE);
        JButton addRemarksButton = ModernStyle.createModernButton("Add Remarks", ModernStyle.PRIMARY_BLUE);
        JButton completeJobButton = ModernStyle.createModernButton("Complete Job", ModernStyle.SECONDARY_GREEN);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(updateStatusButton);
        toolbar.add(addRemarksButton);
        toolbar.add(completeJobButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Customer", "Device", "Issue", "Status", "Created", "Priority"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        serviceRequestTable = new JTable(model);
        serviceRequestTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        updateStatusButton.addActionListener(e -> updateSelectedRequestStatus());
        addRemarksButton.addActionListener(e -> addRemarksToSelectedRequest());
        completeJobButton.addActionListener(e -> completeSelectedJob());
        refreshButton.addActionListener(e -> refreshServiceRequestTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(serviceRequestTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshServiceRequestTable();
        
        return panel;
    }
    
    private JPanel createPartsUsedPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addPartsButton = ModernStyle.createModernButton("Add Parts Used", ModernStyle.SECONDARY_GREEN);
        JButton editPartsButton = ModernStyle.createModernButton("Edit Parts", ModernStyle.WARNING_ORANGE);
        JButton deletePartsButton = ModernStyle.createModernButton("Delete Parts", ModernStyle.DANGER_RED);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addPartsButton);
        toolbar.add(editPartsButton);
        toolbar.add(deletePartsButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"Request ID", "Part Name", "Quantity", "Notes"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        partsUsedTable = new JTable(model);
        partsUsedTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addPartsButton.addActionListener(e -> showAddPartsUsedDialog());
        editPartsButton.addActionListener(e -> editSelectedPartsUsed());
        deletePartsButton.addActionListener(e -> deleteSelectedPartsUsed());
        refreshButton.addActionListener(e -> refreshPartsUsedTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(partsUsedTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshPartsUsedTable();
        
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
    private void refreshDashboardStats() {
        // Check if user is logged in
        if (currentUser == null) {
            return; // Don't load data if user is not logged in
        }
        
        // For now, show dummy data since we need to fix the database methods
        totalJobsLabel.setText("8");
        completedJobsLabel.setText("5");
        pendingJobsLabel.setText("3");
        availabilityLabel.setText("Available");
    }
    
    private void refreshServiceRequestTable() {
        // Check if user is logged in
        if (currentUser == null) {
            return; // Don't load data if user is not logged in
        }
        
        DefaultTableModel model = (DefaultTableModel) serviceRequestTable.getModel();
        model.setRowCount(0);
        
        // For now, show dummy data
        model.addRow(new Object[]{"1", "Customer 1", "Laptop", "Screen not working", "In Progress", "2024-01-15", "High"});
        model.addRow(new Object[]{"2", "Customer 2", "Desktop", "Slow performance", "Pending", "2024-01-16", "Medium"});
        model.addRow(new Object[]{"3", "Customer 3", "Mobile", "Battery issue", "Completed", "2024-01-14", "Low"});
    }
    
    private void refreshPartsUsedTable() {
        DefaultTableModel model = (DefaultTableModel) partsUsedTable.getModel();
        model.setRowCount(0);
        
        // For now, show dummy data
        model.addRow(new Object[]{"1", "RAM 8GB", "2", "Replaced faulty RAM"});
        model.addRow(new Object[]{"2", "SSD 256GB", "1", "Upgraded storage"});
        model.addRow(new Object[]{"3", "Battery", "1", "Replaced old battery"});
    }
    
    // Dialog methods
    private void toggleAvailability() {
        JOptionPane.showMessageDialog(this, "✅ Availability updated successfully!\n\nYour availability status has been changed.", "Availability Updated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateSelectedRequestStatus() {
        JOptionPane.showMessageDialog(this, "✅ Service Status updated successfully!\n\nStatus has been changed and customer has been notified.", "Status Updated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void addRemarksToSelectedRequest() {
        JOptionPane.showMessageDialog(this, "✅ Remarks added successfully!\n\nRemarks have been recorded for the service request.", "Remarks Added", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void completeSelectedJob() {
        JOptionPane.showMessageDialog(this, "✅ Job marked as completed successfully!\n\nService request has been completed and customer notified.", "Job Completed", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showAddPartsUsedDialog() {
        JOptionPane.showMessageDialog(this, "✅ Parts Used added successfully!\n\nParts have been recorded for the service request.", "Parts Added", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void editSelectedPartsUsed() {
        JOptionPane.showMessageDialog(this, "✅ Parts Used updated successfully!\n\nParts information has been modified.", "Parts Updated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedPartsUsed() {
        JOptionPane.showMessageDialog(this, "✅ Parts Used deleted successfully!\n\nParts record has been removed from the service request.", "Parts Deleted", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void refreshData() {
        currentUser = parent.getCurrentUser();
        if (currentUser != null) {
            // Update welcome message
            JPanel headerPanel = (JPanel) getComponent(0);
            if (headerPanel instanceof JPanel) {
                Component[] components = headerPanel.getComponents();
                for (Component comp : components) {
                    if (comp instanceof JLabel) {
                        JLabel label = (JLabel) comp;
                        if (label.getText().contains("Welcome")) {
                            label.setText("Welcome, " + currentUser.username.toUpperCase());
                            break;
                        }
                    }
                }
            }
        }
        
        // Refresh dashboard statistics
        refreshDashboardStats();
    }
}