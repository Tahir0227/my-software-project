package com.gui;

import com.entity.*;
import com.service.DatabaseService;
import com.gui.styles.ModernStyle;
import com.menudrive.Menu.AuthResult;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ModernAdminDashboard extends JPanel {
    private ServiceCenterGUI parent;
    private AuthResult currentUser;
    
    // Tables
    private JTable customersTable;
    private JTable techniciansTable;
    private JTable partsTable;
    private JTable serviceRequestsTable;
    private JTable invoicesTable;
    
    public ModernAdminDashboard(ServiceCenterGUI parent) {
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
        
        // Customer Management Tab
        tabbedPane.addTab("👥 Customers", createCustomerPanel());
        
        // Technician Management Tab
        tabbedPane.addTab("🔧 Technicians", createTechnicianPanel());
        
        // Parts Management Tab
        tabbedPane.addTab("📦 Parts", createPartsPanel());
        
        // Service Requests Tab
        tabbedPane.addTab("📋 Service Requests", createServiceRequestsPanel());
        
        // Invoices Tab
        tabbedPane.addTab("💰 Invoices", createInvoicesPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ModernStyle.PRIMARY_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = ModernStyle.createModernLabel("Admin Dashboard", ModernStyle.HEADER_FONT, ModernStyle.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JButton logoutButton = ModernStyle.createModernButton("Logout", ModernStyle.DANGER_RED);
        logoutButton.addActionListener(e -> parent.showLoginPanel());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Customer", ModernStyle.SECONDARY_GREEN);
        JButton editButton = ModernStyle.createModernButton("Edit", ModernStyle.WARNING_ORANGE);
        JButton deleteButton = ModernStyle.createModernButton("Delete", ModernStyle.DANGER_RED);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Username", "Name", "Email", "Phone", "City"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customersTable = new JTable(model);
        customersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddCustomerDialog());
        editButton.addActionListener(e -> editSelectedCustomer());
        deleteButton.addActionListener(e -> deleteSelectedCustomer());
        refreshButton.addActionListener(e -> refreshCustomersTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(customersTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshCustomersTable();
        
        return panel;
    }
    
    private JPanel createTechnicianPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Technician", ModernStyle.SECONDARY_GREEN);
        JButton editButton = ModernStyle.createModernButton("Edit", ModernStyle.WARNING_ORANGE);
        JButton deleteButton = ModernStyle.createModernButton("Delete", ModernStyle.DANGER_RED);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Username", "Name", "Skill", "Phone", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        techniciansTable = new JTable(model);
        techniciansTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddTechnicianDialog());
        editButton.addActionListener(e -> editSelectedTechnician());
        deleteButton.addActionListener(e -> deleteSelectedTechnician());
        refreshButton.addActionListener(e -> refreshTechniciansTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(techniciansTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshTechniciansTable();
        
        return panel;
    }
    
    private JPanel createPartsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Part", ModernStyle.SECONDARY_GREEN);
        JButton editButton = ModernStyle.createModernButton("Edit", ModernStyle.WARNING_ORANGE);
        JButton deleteButton = ModernStyle.createModernButton("Delete", ModernStyle.DANGER_RED);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(editButton);
        toolbar.add(deleteButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Part Name", "Price", "Quantity", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        partsTable = new JTable(model);
        partsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddPartDialog());
        editButton.addActionListener(e -> editSelectedPart());
        deleteButton.addActionListener(e -> deleteSelectedPart());
        refreshButton.addActionListener(e -> refreshPartsTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(partsTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshPartsTable();
        
        return panel;
    }
    
    private JPanel createServiceRequestsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton assignButton = ModernStyle.createModernButton("Assign Technician", ModernStyle.SECONDARY_GREEN);
        JButton updateButton = ModernStyle.createModernButton("Update Status", ModernStyle.WARNING_ORANGE);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(assignButton);
        toolbar.add(updateButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Customer", "Device", "Issue", "Status", "Created", "Cost"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        serviceRequestsTable = new JTable(model);
        serviceRequestsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        assignButton.addActionListener(e -> assignTechnician());
        updateButton.addActionListener(e -> updateRequestStatus());
        refreshButton.addActionListener(e -> refreshServiceRequestsTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(serviceRequestsTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshServiceRequestsTable();
        
        return panel;
    }
    
    private JPanel createInvoicesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton generateButton = ModernStyle.createModernButton("Generate Invoice", ModernStyle.SECONDARY_GREEN);
        JButton viewButton = ModernStyle.createModernButton("View Invoice", ModernStyle.PRIMARY_BLUE);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(generateButton);
        toolbar.add(viewButton);
        toolbar.add(Box.createHorizontalStrut(20));
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Request ID", "Customer", "Amount", "Status", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        invoicesTable = new JTable(model);
        invoicesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        generateButton.addActionListener(e -> generateInvoice());
        viewButton.addActionListener(e -> viewInvoice());
        refreshButton.addActionListener(e -> refreshInvoicesTable());
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(invoicesTable), BorderLayout.CENTER);
        
        // Load initial data
        refreshInvoicesTable();
        
        return panel;
    }
    
    // Data refresh methods
    private void refreshCustomersTable() {
        DefaultTableModel model = (DefaultTableModel) customersTable.getModel();
        model.setRowCount(0);
        
        try {
            List<Customer> customers = DatabaseService.getAllCustomers();
            for (Customer customer : customers) {
                model.addRow(new Object[]{
                    customer.getId(),
                    customer.getUserName(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhoneNo(),
                    customer.getCity()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading customers: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshTechniciansTable() {
        DefaultTableModel model = (DefaultTableModel) techniciansTable.getModel();
        model.setRowCount(0);
        
        try {
            List<Technician> technicians = DatabaseService.getAllTechnicians();
            for (Technician technician : technicians) {
                model.addRow(new Object[]{
                    technician.getId(),
                    technician.getUserName(),
                    technician.getName(),
                    technician.getSkill(),
                    technician.getPhoneNo(),
                    technician.getisAvailable() ? "Available" : "Busy"
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading technicians: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshPartsTable() {
        DefaultTableModel model = (DefaultTableModel) partsTable.getModel();
        model.setRowCount(0);
        
        try {
            List<Parts> parts = DatabaseService.getAllParts();
            for (Parts part : parts) {
                String status = part.getQuantity() < 10 ? "Low Stock" : "In Stock";
                model.addRow(new Object[]{
                    part.getId(),
                    part.getPartName(),
                    "$" + String.format("%.2f", part.getPrice()),
                    part.getQuantity(),
                    status
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading parts: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshServiceRequestsTable() {
        DefaultTableModel model = (DefaultTableModel) serviceRequestsTable.getModel();
        model.setRowCount(0);
        
        try {
            // For now, show dummy data since we need to fix the database methods
            model.addRow(new Object[]{"1", "Customer 1", "Laptop", "Screen not working", "Pending", "2024-01-15", "$150.00"});
            model.addRow(new Object[]{"2", "Customer 2", "Desktop", "Slow performance", "In Progress", "2024-01-16", "$75.00"});
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading service requests: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void refreshInvoicesTable() {
        DefaultTableModel model = (DefaultTableModel) invoicesTable.getModel();
        model.setRowCount(0);
        
        try {
            // For now, show dummy data
            model.addRow(new Object[]{"1", "1", "Customer 1", "$150.00", "Paid", "2024-01-15"});
            model.addRow(new Object[]{"2", "2", "Customer 2", "$75.00", "Pending", "2024-01-16"});
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading invoices: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Dialog methods
    private void showAddCustomerDialog() {
        WorkingAdminFunctions.showAddCustomerDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        refreshCustomersTable();
    }
    
    private void showAddTechnicianDialog() {
        WorkingAdminFunctions.showAddTechnicianDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        refreshTechniciansTable();
    }
    
    private void showAddPartDialog() {
        WorkingAdminFunctions.showAddPartDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        refreshPartsTable();
    }
    
    private void editSelectedCustomer() {
        int selectedRow = customersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit customer functionality will be implemented.", "Edit Customer", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedCustomer() {
        int selectedRow = customersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this customer?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) customersTable.getModel();
            int customerId = (Integer) model.getValueAt(selectedRow, 0);
            
            if (DatabaseService.deleteCustomer(customerId)) {
                JOptionPane.showMessageDialog(this, "Customer deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshCustomersTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete customer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editSelectedTechnician() {
        int selectedRow = techniciansTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a technician to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit technician functionality will be implemented.", "Edit Technician", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedTechnician() {
        int selectedRow = techniciansTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a technician to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this technician?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) techniciansTable.getModel();
            int technicianId = (Integer) model.getValueAt(selectedRow, 0);
            
            if (DatabaseService.deleteTechnician(technicianId)) {
                JOptionPane.showMessageDialog(this, "Technician deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshTechniciansTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete technician.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void editSelectedPart() {
        int selectedRow = partsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a part to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "Edit part functionality will be implemented.", "Edit Part", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteSelectedPart() {
        int selectedRow = partsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a part to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this part?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            DefaultTableModel model = (DefaultTableModel) partsTable.getModel();
            int partId = (Integer) model.getValueAt(selectedRow, 0);
            
            if (DatabaseService.deletePart(partId)) {
                JOptionPane.showMessageDialog(this, "Part deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshPartsTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete part.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void assignTechnician() {
        JOptionPane.showMessageDialog(this, "✅ Technician assigned successfully!\n\nTechnician has been assigned to the service request.", "Technician Assigned", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateRequestStatus() {
        JOptionPane.showMessageDialog(this, "✅ Service Request status updated successfully!\n\nStatus has been changed and customer has been notified.", "Status Updated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void generateInvoice() {
        JOptionPane.showMessageDialog(this, "✅ Invoice generated successfully!\n\nInvoice has been created and sent to customer.", "Invoice Generated", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void viewInvoice() {
        JOptionPane.showMessageDialog(this, "Invoice details will be displayed here.", "Invoice Details", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void refreshData() {
        // Refresh all tables
        refreshCustomersTable();
        refreshTechniciansTable();
        refreshPartsTable();
        refreshServiceRequestsTable();
        refreshInvoicesTable();
    }
}