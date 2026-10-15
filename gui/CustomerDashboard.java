package com.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;

public class CustomerDashboard extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private ServiceCenterGUI parent;
    private AuthResult currentUser;
    
    // Main components
    private JTabbedPane tabbedPane;
    private JLabel welcomeLabel;
    private JButton logoutButton;
    
    // Dashboard tab
    private CustomerOverviewPanel overviewPanel;
    
    // Service Requests tab
    private CustomerServiceRequestsPanel serviceRequestsPanel;
    
    // Invoices tab
    private CustomerInvoicesPanel invoicesPanel;
    
    public CustomerDashboard(ServiceCenterGUI parent) {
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
        overviewPanel = new CustomerOverviewPanel();
        serviceRequestsPanel = new CustomerServiceRequestsPanel();
        invoicesPanel = new CustomerInvoicesPanel();
        
        // Add tabs
        tabbedPane.addTab("📊 Overview", new ImageIcon(), overviewPanel, "Account Overview");
        tabbedPane.addTab("📋 My Requests", new ImageIcon(), serviceRequestsPanel, "Service Requests");
        tabbedPane.addTab("💰 Invoices", new ImageIcon(), invoicesPanel, "Billing & Invoices");
        
        // Header components
        welcomeLabel = new JLabel("Welcome, Customer");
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
                    CustomerDashboard.this,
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
        overviewPanel.refreshData();
        serviceRequestsPanel.refreshData();
        invoicesPanel.refreshData();
    }
    
    // Customer Overview Panel
    private class CustomerOverviewPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JLabel totalRequestsLabel;
        private JLabel pendingRequestsLabel;
        private JLabel completedRequestsLabel;
        private JLabel totalSpentLabel;
        private JLabel accountInfoLabel;
        
        public CustomerOverviewPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Create main content panel
            JPanel contentPanel = new JPanel(new BorderLayout());
            contentPanel.setBackground(Color.WHITE);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            
            // Stats panel
            JPanel statsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
            statsPanel.setBackground(Color.WHITE);
            
            // Create stat cards
            totalRequestsLabel = createStatCard("Total Requests", "0", new Color(52, 152, 219));
            pendingRequestsLabel = createStatCard("Pending Requests", "0", new Color(241, 196, 15));
            completedRequestsLabel = createStatCard("Completed Requests", "0", new Color(46, 204, 113));
            totalSpentLabel = createStatCard("Total Spent", "$0.00", new Color(155, 89, 182));
            accountInfoLabel = createStatCard("Account Status", "Active", new Color(230, 126, 34));
            
            statsPanel.add(totalRequestsLabel);
            statsPanel.add(pendingRequestsLabel);
            statsPanel.add(completedRequestsLabel);
            statsPanel.add(totalSpentLabel);
            statsPanel.add(accountInfoLabel);
            
            // Add empty panel for spacing
            statsPanel.add(new JPanel());
            
            // Account info panel
            JPanel accountPanel = createAccountInfoPanel();
            
            contentPanel.add(statsPanel, BorderLayout.CENTER);
            contentPanel.add(accountPanel, BorderLayout.SOUTH);
            
            add(contentPanel, BorderLayout.CENTER);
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
        
        private JPanel createAccountInfoPanel() {
            JPanel accountPanel = new JPanel(new BorderLayout());
            accountPanel.setBackground(Color.WHITE);
            accountPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
            
            JLabel titleLabel = new JLabel("Account Information", JLabel.CENTER);
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            titleLabel.setForeground(new Color(41, 128, 185));
            
            JPanel infoPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            infoPanel.setOpaque(false);
            
            JLabel nameLabel = new JLabel("Name:");
            nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            JLabel nameValue = new JLabel("John Doe");
            nameValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            JLabel emailLabel = new JLabel("Email:");
            emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            JLabel emailValue = new JLabel("john.doe@email.com");
            emailValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            JLabel phoneLabel = new JLabel("Phone:");
            phoneLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            JLabel phoneValue = new JLabel("123-456-7890");
            phoneValue.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            
            infoPanel.add(nameLabel);
            infoPanel.add(nameValue);
            infoPanel.add(emailLabel);
            infoPanel.add(emailValue);
            infoPanel.add(phoneLabel);
            infoPanel.add(phoneValue);
            
            accountPanel.add(titleLabel, BorderLayout.NORTH);
            accountPanel.add(infoPanel, BorderLayout.CENTER);
            
            return accountPanel;
        }
        
        public void refreshData() {
            // This would integrate with your existing Menu methods to get real data
            // For now, we'll show sample data
            totalRequestsLabel.setText("8");
            pendingRequestsLabel.setText("2");
            completedRequestsLabel.setText("6");
            totalSpentLabel.setText("$2,450.00");
            accountInfoLabel.setText("Active");
        }
    }
    
    // Customer Service Requests Panel
    private class CustomerServiceRequestsPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable requestsTable;
        private DefaultTableModel tableModel;
        private JButton newRequestButton;
        private JButton refreshButton;
        
        public CustomerServiceRequestsPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Request ID", "Issue", "Date", "Status", "Technician", "Priority"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            requestsTable = new JTable(tableModel);
            requestsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            requestsTable.setRowHeight(25);
            requestsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            requestsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            // Color code rows based on status
            requestsTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected) {
                        String status = (String) table.getValueAt(row, 3);
                        if ("Pending".equals(status)) {
                            c.setBackground(new Color(255, 255, 200));
                        } else if ("In Progress".equals(status)) {
                            c.setBackground(new Color(200, 230, 255));
                        } else if ("Completed".equals(status)) {
                            c.setBackground(new Color(200, 255, 200));
                        } else {
                            c.setBackground(Color.WHITE);
                        }
                    }
                    
                    return c;
                }
            });
            
            JScrollPane scrollPane = new JScrollPane(requestsTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            newRequestButton = new JButton("New Service Request");
            newRequestButton.setBackground(new Color(46, 204, 113));
            newRequestButton.setForeground(Color.WHITE);
            newRequestButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            newRequestButton.setFocusPainted(false);
            newRequestButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            toolbar.add(newRequestButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayRequests(currentUser.userId) to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, "Computer won't start", "2024-01-15", "In Progress", "Mike Johnson", "High"};
            Object[] sampleData2 = {1002, "Slow performance", "2024-01-16", "Pending", "", "Medium"};
            Object[] sampleData3 = {1003, "Screen flickering", "2024-01-14", "Completed", "Sarah Wilson", "Low"};
            Object[] sampleData4 = {1004, "Keyboard not working", "2024-01-17", "Pending", "", "Medium"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
            tableModel.addRow(sampleData3);
            tableModel.addRow(sampleData4);
        }
    }
    
    // Customer Invoices Panel
    private class CustomerInvoicesPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable invoicesTable;
        private DefaultTableModel tableModel;
        private JButton viewInvoiceButton;
        private JButton refreshButton;
        
        public CustomerInvoicesPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Invoice ID", "Request ID", "Issue", "Total Amount", "Date", "Status"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            invoicesTable = new JTable(tableModel);
            invoicesTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            invoicesTable.setRowHeight(25);
            invoicesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            invoicesTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            // Color code rows based on payment status
            invoicesTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected) {
                        String status = (String) table.getValueAt(row, 5);
                        if ("Paid".equals(status)) {
                            c.setBackground(new Color(200, 255, 200));
                        } else if ("Pending".equals(status)) {
                            c.setBackground(new Color(255, 255, 200));
                        } else if ("Overdue".equals(status)) {
                            c.setBackground(new Color(255, 200, 200));
                        } else {
                            c.setBackground(Color.WHITE);
                        }
                    }
                    
                    return c;
                }
            });
            
            JScrollPane scrollPane = new JScrollPane(invoicesTable);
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
            viewInvoiceButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            toolbar.add(viewInvoiceButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayInvoices() filtered by customer to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {2001, 1001, "Computer won't start", "$799.98", "2024-01-15", "Paid"};
            Object[] sampleData2 = {2002, 1002, "Slow performance", "$639.99", "2024-01-16", "Pending"};
            Object[] sampleData3 = {2003, 1003, "Screen flickering", "$449.99", "2024-01-14", "Paid"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
            tableModel.addRow(sampleData3);
        }
    }
}
