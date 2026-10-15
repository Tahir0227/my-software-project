package com.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;
import com.entity.Customer;
import com.entity.Technician;
import com.entity.Parts;
import com.entity.PartsUsed;
import com.service.Service_Request;
import com.service.Service_Manage;

public class AdminDashboard extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private ServiceCenterGUI parent;
    private AuthResult currentUser;
    
    // Main components
    private JTabbedPane tabbedPane;
    private JLabel welcomeLabel;
    private JButton logoutButton;
    
    // User Management tabs
    private CustomerManagementPanel customerPanel;
    private TechnicianManagementPanel technicianPanel;
    
    // Inventory Management tab
    private PartsManagementPanel partsPanel;
    
    // Service Management tabs
    private ServiceRequestPanel serviceRequestPanel;
    private ServiceManagementPanel serviceManagementPanel;
    
    // Billing tab
    private BillingPanel billingPanel;
    
    // Dashboard tab
    private DashboardOverviewPanel dashboardPanel;
    
    public AdminDashboard(ServiceCenterGUI parent) {
        this.parent = parent;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setBackground(new Color(240, 248, 255));
        setLayout(new BorderLayout());
        
        // Create main tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setBackground(new Color(52, 152, 219));
        tabbedPane.setForeground(Color.WHITE);
        
        // Initialize panels
        dashboardPanel = new DashboardOverviewPanel();
        customerPanel = new CustomerManagementPanel();
        technicianPanel = new TechnicianManagementPanel();
        partsPanel = new PartsManagementPanel();
        serviceRequestPanel = new ServiceRequestPanel();
        serviceManagementPanel = new ServiceManagementPanel();
        billingPanel = new BillingPanel();
        
        // Add tabs
        tabbedPane.addTab("📊 Dashboard", new ImageIcon(), dashboardPanel, "System Overview");
        tabbedPane.addTab("👥 Customers", new ImageIcon(), customerPanel, "Customer Management");
        tabbedPane.addTab("🔧 Technicians", new ImageIcon(), technicianPanel, "Technician Management");
        tabbedPane.addTab("📦 Parts", new ImageIcon(), partsPanel, "Inventory Management");
        tabbedPane.addTab("📋 Requests", new ImageIcon(), serviceRequestPanel, "Service Requests");
        tabbedPane.addTab("⚙️ Services", new ImageIcon(), serviceManagementPanel, "Service Management");
        tabbedPane.addTab("💰 Billing", new ImageIcon(), billingPanel, "Invoice Management");
        
        // Header components
        welcomeLabel = new JLabel("Welcome, Admin");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        welcomeLabel.setForeground(new Color(41, 128, 185));
        
        logoutButton = new JButton("LOGOUT");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void setupLayout() {
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.setOpaque(false);
        leftPanel.add(welcomeLabel);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setOpaque(false);
        rightPanel.add(logoutButton);
        
        headerPanel.add(leftPanel, BorderLayout.WEST);
        headerPanel.add(rightPanel, BorderLayout.EAST);
        
        // Add components to main panel
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(
                    AdminDashboard.this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                
                if (result == JOptionPane.YES_OPTION) {
                    parent.showLoginPanel();
                }
            }
        });
    }
    
    public void refreshData() {
        currentUser = parent.getCurrentUser();
        if (currentUser != null) {
            welcomeLabel.setText("Welcome, " + currentUser.username.toUpperCase());
        }
        
        // Refresh all panels
        dashboardPanel.refreshData();
        customerPanel.refreshData();
        technicianPanel.refreshData();
        partsPanel.refreshData();
        serviceRequestPanel.refreshData();
        serviceManagementPanel.refreshData();
        billingPanel.refreshData();
    }
    
    // Dashboard Overview Panel
    private class DashboardOverviewPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JLabel totalCustomersLabel;
        private JLabel totalTechniciansLabel;
        private JLabel pendingRequestsLabel;
        private JLabel completedServicesLabel;
        private JLabel totalRevenueLabel;
        
        public DashboardOverviewPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Create stats panel
            JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
            statsPanel.setBackground(Color.WHITE);
            statsPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            
            // Create stat cards
            totalCustomersLabel = createStatCard("Total Customers", "0", new Color(52, 152, 219));
            totalTechniciansLabel = createStatCard("Active Technicians", "0", new Color(46, 204, 113));
            pendingRequestsLabel = createStatCard("Pending Requests", "0", new Color(241, 196, 15));
            completedServicesLabel = createStatCard("Completed Services", "0", new Color(155, 89, 182));
            totalRevenueLabel = createStatCard("Total Revenue", "$0.00", new Color(230, 126, 34));
            
            statsPanel.add(totalCustomersLabel);
            statsPanel.add(totalTechniciansLabel);
            statsPanel.add(pendingRequestsLabel);
            statsPanel.add(completedServicesLabel);
            statsPanel.add(totalRevenueLabel);
            
            // Add empty panel for spacing
            statsPanel.add(new JPanel());
            
            add(statsPanel, BorderLayout.CENTER);
        }
        
        private JLabel createStatCard(String title, String value, Color color) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
            
            JLabel titleLabel = new JLabel(title, JLabel.CENTER);
            titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            titleLabel.setForeground(new Color(100, 100, 100));
            
            JLabel valueLabel = new JLabel(value, JLabel.CENTER);
            valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
            valueLabel.setForeground(color);
            
            card.add(titleLabel, BorderLayout.NORTH);
            card.add(valueLabel, BorderLayout.CENTER);
            
            return new JLabel() {
                @Override
                public void setText(String text) {
                    valueLabel.setText(text);
                }
            };
        }
        
        public void refreshData() {
            // This would integrate with your existing Menu methods to get real data
            // For now, we'll show sample data
            totalCustomersLabel.setText("25");
            totalTechniciansLabel.setText("8");
            pendingRequestsLabel.setText("12");
            completedServicesLabel.setText("156");
            totalRevenueLabel.setText("$12,450.00");
        }
    }
    
    // Customer Management Panel
    private class CustomerManagementPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable customerTable;
        private DefaultTableModel tableModel;
        private JButton addCustomerButton;
        private JButton refreshButton;
        private JTextField searchField;
        
        public CustomerManagementPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"ID", "Username", "Name", "Email", "Phone", "City"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            customerTable = new JTable(tableModel);
            customerTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            customerTable.setRowHeight(25);
            customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            customerTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(customerTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            addCustomerButton = new JButton("Add Customer");
            addCustomerButton.setBackground(new Color(46, 204, 113));
            addCustomerButton.setForeground(Color.WHITE);
            addCustomerButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            addCustomerButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            searchField = new JTextField(20);
            searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            
            JLabel searchLabel = new JLabel("Search:");
            searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            toolbar.add(searchLabel);
            toolbar.add(searchField);
            toolbar.add(Box.createHorizontalStrut(20));
            toolbar.add(addCustomerButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayCustomers() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1, "john_doe", "John Doe", "john@email.com", "123-456-7890", "New York"};
            Object[] sampleData2 = {2, "jane_smith", "Jane Smith", "jane@email.com", "098-765-4321", "Los Angeles"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
        }
    }
    
    // Technician Management Panel
    private class TechnicianManagementPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable technicianTable;
        private DefaultTableModel tableModel;
        private JButton addTechnicianButton;
        private JButton refreshButton;
        
        public TechnicianManagementPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"ID", "Username", "Name", "Phone", "Skill", "Available"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            technicianTable = new JTable(tableModel);
            technicianTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            technicianTable.setRowHeight(25);
            technicianTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(technicianTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            addTechnicianButton = new JButton("Add Technician");
            addTechnicianButton.setBackground(new Color(46, 204, 113));
            addTechnicianButton.setForeground(Color.WHITE);
            addTechnicianButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            addTechnicianButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            toolbar.add(addTechnicianButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayTechnician() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1, "tech1", "Mike Johnson", "555-0123", "Electronics", "Yes"};
            Object[] sampleData2 = {2, "tech2", "Sarah Wilson", "555-0456", "Software", "No"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
        }
    }
    
    // Parts Management Panel
    private class PartsManagementPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable partsTable;
        private DefaultTableModel tableModel;
        private JButton addPartButton;
        private JButton refreshButton;
        
        public PartsManagementPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Part No", "Part Name", "Quantity", "Price"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            partsTable = new JTable(tableModel);
            partsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            partsTable.setRowHeight(25);
            partsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(partsTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            addPartButton = new JButton("Add Part");
            addPartButton.setBackground(new Color(46, 204, 113));
            addPartButton.setForeground(Color.WHITE);
            addPartButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            addPartButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            toolbar.add(addPartButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayParts() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, "Motherboard", 15, 299.99};
            Object[] sampleData2 = {1002, "RAM 8GB", 25, 89.99};
            Object[] sampleData3 = {1003, "SSD 256GB", 20, 149.99};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
            tableModel.addRow(sampleData3);
        }
    }
    
    // Service Request Panel
    private class ServiceRequestPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable requestTable;
        private DefaultTableModel tableModel;
        private JButton acceptRequestButton;
        private JButton refreshButton;
        
        public ServiceRequestPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Request ID", "Customer ID", "Issue", "Date", "Status"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            requestTable = new JTable(tableModel);
            requestTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            requestTable.setRowHeight(25);
            requestTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(requestTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            acceptRequestButton = new JButton("Accept Request");
            acceptRequestButton.setBackground(new Color(46, 204, 113));
            acceptRequestButton.setForeground(Color.WHITE);
            acceptRequestButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            acceptRequestButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            toolbar.add(acceptRequestButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayRequests() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, 1, "Computer won't start", "2024-01-15", "Pending"};
            Object[] sampleData2 = {1002, 2, "Slow performance", "2024-01-16", "Pending"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
        }
    }
    
    // Service Management Panel
    private class ServiceManagementPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable serviceTable;
        private DefaultTableModel tableModel;
        private JButton setPartsButton;
        private JButton markCompletedButton;
        private JButton refreshButton;
        
        public ServiceManagementPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Request ID", "Customer ID", "Issue", "Technician", "Status", "Complete Date"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            serviceTable = new JTable(tableModel);
            serviceTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            serviceTable.setRowHeight(25);
            serviceTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(serviceTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            setPartsButton = new JButton("Set Parts Used");
            setPartsButton.setBackground(new Color(241, 196, 15));
            setPartsButton.setForeground(Color.WHITE);
            setPartsButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            setPartsButton.setFocusPainted(false);
            
            markCompletedButton = new JButton("Mark Completed");
            markCompletedButton.setBackground(new Color(46, 204, 113));
            markCompletedButton.setForeground(Color.WHITE);
            markCompletedButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            markCompletedButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            toolbar.add(setPartsButton);
            toolbar.add(markCompletedButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.diaplayAcceptedRequest() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, 1, "Computer won't start", "Mike Johnson", "In Progress", ""};
            Object[] sampleData2 = {1002, 2, "Slow performance", "Sarah Wilson", "In Progress", ""};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
        }
    }
    
    // Billing Panel
    private class BillingPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable invoiceTable;
        private DefaultTableModel tableModel;
        private JButton viewInvoiceButton;
        private JButton refreshButton;
        
        public BillingPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Invoice ID", "Request ID", "Customer", "Total Amount", "Parts Cost", "Service Cost"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            invoiceTable = new JTable(tableModel);
            invoiceTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            invoiceTable.setRowHeight(25);
            invoiceTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            JScrollPane scrollPane = new JScrollPane(invoiceTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            viewInvoiceButton = new JButton("View Invoice");
            viewInvoiceButton.setBackground(new Color(46, 204, 113));
            viewInvoiceButton.setForeground(Color.WHITE);
            viewInvoiceButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            viewInvoiceButton.setFocusPainted(false);
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            
            toolbar.add(viewInvoiceButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayInvoices() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {2001, 1001, "John Doe", "$799.98", "$299.98", "$500.00"};
            Object[] sampleData2 = {2002, 1002, "Jane Smith", "$639.99", "$139.99", "$500.00"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
        }
    }
}
