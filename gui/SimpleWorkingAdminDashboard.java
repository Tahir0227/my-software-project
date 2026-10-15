package com.gui;

import com.entity.*;
import com.service.DatabaseService;
import com.gui.styles.ModernStyle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SimpleWorkingAdminDashboard extends JPanel {
    private ServiceCenterGUI parent;
    
    public SimpleWorkingAdminDashboard(ServiceCenterGUI parent) {
        this.parent = parent;
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(ModernStyle.WHITE);
        
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ModernStyle.PRIMARY_BLUE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = ModernStyle.createModernLabel("Admin Dashboard", ModernStyle.HEADER_FONT, ModernStyle.WHITE);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        
        JButton logoutButton = ModernStyle.createModernButton("Logout", ModernStyle.DANGER_RED);
        logoutButton.addActionListener(e -> parent.showLoginPanel());
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(ModernStyle.WHITE);
        
        // Customer Management Tab
        tabbedPane.addTab("👥 Customers", createCustomerPanel());
        
        // Technician Management Tab
        tabbedPane.addTab("🔧 Technicians", createTechnicianPanel());
        
        // Parts Management Tab
        tabbedPane.addTab("📦 Parts", createPartsPanel());
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Customer", ModernStyle.SECONDARY_GREEN);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Username", "Name", "Email", "Phone", "City"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddCustomerDialog());
        refreshButton.addActionListener(e -> refreshCustomerTable(model));
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(table), BorderLayout.CENTER);
        
        // Load initial data
        refreshCustomerTable(model);
        
        return panel;
    }
    
    private JPanel createTechnicianPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Technician", ModernStyle.SECONDARY_GREEN);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Username", "Name", "Skill", "Phone", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddTechnicianDialog());
        refreshButton.addActionListener(e -> refreshTechnicianTable(model));
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(table), BorderLayout.CENTER);
        
        // Load initial data
        refreshTechnicianTable(model);
        
        return panel;
    }
    
    private JPanel createPartsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(ModernStyle.WHITE);
        
        // Toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.setBackground(ModernStyle.WHITE);
        
        JButton addButton = ModernStyle.createModernButton("Add Part", ModernStyle.SECONDARY_GREEN);
        JButton refreshButton = ModernStyle.createModernButton("Refresh", ModernStyle.PRIMARY_BLUE);
        
        toolbar.add(addButton);
        toolbar.add(refreshButton);
        
        // Table
        String[] columns = {"ID", "Part Name", "Price", "Quantity", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Event handlers
        addButton.addActionListener(e -> showAddPartDialog());
        refreshButton.addActionListener(e -> refreshPartsTable(model));
        
        panel.add(toolbar, BorderLayout.NORTH);
        panel.add(ModernStyle.createModernScrollPane(table), BorderLayout.CENTER);
        
        // Load initial data
        refreshPartsTable(model);
        
        return panel;
    }
    
    // Data refresh methods
    private void refreshCustomerTable(DefaultTableModel model) {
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
    
    private void refreshTechnicianTable(DefaultTableModel model) {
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
    
    private void refreshPartsTable(DefaultTableModel model) {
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
    
    // Dialog methods
    private void showAddCustomerDialog() {
        WorkingAdminFunctions.showAddCustomerDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        // Refresh all tables
        refreshAllTables();
    }
    
    private void showAddTechnicianDialog() {
        WorkingAdminFunctions.showAddTechnicianDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        // Refresh all tables
        refreshAllTables();
    }
    
    private void showAddPartDialog() {
        WorkingAdminFunctions.showAddPartDialog((JFrame) SwingUtilities.getWindowAncestor(this));
        // Refresh all tables
        refreshAllTables();
    }
    
    private void refreshAllTables() {
        // This will refresh all tables when called
        SwingUtilities.invokeLater(() -> {
            // Find and refresh all tables
            Component[] components = getComponents();
            for (Component comp : components) {
                if (comp instanceof JTabbedPane) {
                    JTabbedPane tabbedPane = (JTabbedPane) comp;
                    for (int i = 0; i < tabbedPane.getTabCount(); i++) {
                        Component tabComponent = tabbedPane.getComponentAt(i);
                        if (tabComponent instanceof JPanel) {
                            refreshPanelTables((JPanel) tabComponent);
                        }
                    }
                }
            }
        });
    }
    
    private void refreshPanelTables(JPanel panel) {
        Component[] components = panel.getComponents();
        for (Component comp : components) {
            if (comp instanceof JScrollPane) {
                JScrollPane scrollPane = (JScrollPane) comp;
                Component view = scrollPane.getViewport().getView();
                if (view instanceof JTable) {
                    JTable table = (JTable) view;
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    
                    // Determine which table this is and refresh accordingly
                    if (model.getColumnCount() == 6 && model.getColumnName(1).equals("Username")) {
                        if (model.getColumnName(2).equals("Name")) {
                            refreshCustomerTable(model);
                        } else {
                            refreshTechnicianTable(model);
                        }
                    } else if (model.getColumnCount() == 5 && model.getColumnName(1).equals("Part Name")) {
                        refreshPartsTable(model);
                    }
                }
            }
        }
    }
}

