package com.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;

public class TechnicianDashboard extends JPanel {
    private static final long serialVersionUID = 1L;
    
    private ServiceCenterGUI parent;
    private AuthResult currentUser;
    
    // Main components
    private JTabbedPane tabbedPane;
    private JLabel welcomeLabel;
    private JButton logoutButton;
    
    // Dashboard tab
    private TechnicianOverviewPanel overviewPanel;
    
    // My Jobs tab
    private MyJobsPanel myJobsPanel;
    
    // Parts Management tab
    private TechnicianPartsPanel partsPanel;
    
    public TechnicianDashboard(ServiceCenterGUI parent) {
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
        overviewPanel = new TechnicianOverviewPanel();
        myJobsPanel = new MyJobsPanel();
        partsPanel = new TechnicianPartsPanel();
        
        // Add tabs
        tabbedPane.addTab("📊 Overview", new ImageIcon(), overviewPanel, "Job Overview");
        tabbedPane.addTab("🔧 My Jobs", new ImageIcon(), myJobsPanel, "Assigned Jobs");
        tabbedPane.addTab("📦 Parts", new ImageIcon(), partsPanel, "Parts Management");
        
        // Header components
        welcomeLabel = new JLabel("Welcome, Technician");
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
                    TechnicianDashboard.this,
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
        myJobsPanel.refreshData();
        partsPanel.refreshData();
    }
    
    // Technician Overview Panel
    private class TechnicianOverviewPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JLabel assignedJobsLabel;
        private JLabel completedJobsLabel;
        private JLabel availableJobsLabel;
        private JLabel mySkillLabel;
        private JLabel availabilityLabel;
        
        public TechnicianOverviewPanel() {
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
            assignedJobsLabel = createStatCard("Assigned Jobs", "0", new Color(52, 152, 219));
            completedJobsLabel = createStatCard("Completed Jobs", "0", new Color(46, 204, 113));
            availableJobsLabel = createStatCard("Available Jobs", "0", new Color(241, 196, 15));
            mySkillLabel = createStatCard("My Skill", "Electronics", new Color(155, 89, 182));
            availabilityLabel = createStatCard("Status", "Available", new Color(230, 126, 34));
            
            statsPanel.add(assignedJobsLabel);
            statsPanel.add(completedJobsLabel);
            statsPanel.add(availableJobsLabel);
            statsPanel.add(mySkillLabel);
            statsPanel.add(availabilityLabel);
            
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
            assignedJobsLabel.setText("3");
            completedJobsLabel.setText("12");
            availableJobsLabel.setText("5");
            mySkillLabel.setText("Electronics");
            availabilityLabel.setText("Available");
        }
    }
    
    // My Jobs Panel
    private class MyJobsPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable jobsTable;
        private DefaultTableModel tableModel;
        private JButton setPartsButton;
        private JButton markCompletedButton;
        private JButton refreshButton;
        
        public MyJobsPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Request ID", "Customer", "Issue", "Request Date", "Status", "Priority"};
            tableModel = new DefaultTableModel(columns, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            jobsTable = new JTable(tableModel);
            jobsTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            jobsTable.setRowHeight(25);
            jobsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            jobsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            // Color code rows based on status
            jobsTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected) {
                        String status = (String) table.getValueAt(row, 4);
                        if ("In Progress".equals(status)) {
                            c.setBackground(new Color(255, 255, 200));
                        } else if ("Completed".equals(status)) {
                            c.setBackground(new Color(200, 255, 200));
                        } else {
                            c.setBackground(Color.WHITE);
                        }
                    }
                    
                    return c;
                }
            });
            
            JScrollPane scrollPane = new JScrollPane(jobsTable);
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
            setPartsButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            markCompletedButton = new JButton("Mark Completed");
            markCompletedButton.setBackground(new Color(46, 204, 113));
            markCompletedButton.setForeground(Color.WHITE);
            markCompletedButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            markCompletedButton.setFocusPainted(false);
            markCompletedButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            toolbar.add(setPartsButton);
            toolbar.add(markCompletedButton);
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.diaplayAcceptedRequest(currentUser.userId) to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, "John Doe", "Computer won't start", "2024-01-15", "In Progress", "High"};
            Object[] sampleData2 = {1002, "Jane Smith", "Slow performance", "2024-01-16", "In Progress", "Medium"};
            Object[] sampleData3 = {1003, "Bob Johnson", "Screen flickering", "2024-01-14", "Completed", "Low"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
            tableModel.addRow(sampleData3);
        }
    }
    
    // Technician Parts Panel
    private class TechnicianPartsPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        
        private JTable partsTable;
        private DefaultTableModel tableModel;
        private JButton refreshButton;
        private JTextField searchField;
        
        public TechnicianPartsPanel() {
            setBackground(Color.WHITE);
            setLayout(new BorderLayout());
            initializeComponents();
        }
        
        private void initializeComponents() {
            // Table setup
            String[] columns = {"Part No", "Part Name", "Quantity", "Price", "Category"};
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
            
            // Color code rows based on quantity
            partsTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    if (!isSelected && column == 2) { // Quantity column
                        try {
                            int quantity = Integer.parseInt(value.toString());
                            if (quantity <= 5) {
                                c.setBackground(new Color(255, 200, 200)); // Low stock - red
                            } else if (quantity <= 15) {
                                c.setBackground(new Color(255, 255, 200)); // Medium stock - yellow
                            } else {
                                c.setBackground(new Color(200, 255, 200)); // Good stock - green
                            }
                        } catch (NumberFormatException e) {
                            c.setBackground(Color.WHITE);
                        }
                    } else if (!isSelected) {
                        c.setBackground(Color.WHITE);
                    }
                    
                    return c;
                }
            });
            
            JScrollPane scrollPane = new JScrollPane(partsTable);
            scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            
            // Toolbar
            JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
            toolbar.setBackground(Color.WHITE);
            toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel searchLabel = new JLabel("Search Parts:");
            searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            
            searchField = new JTextField(20);
            searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            
            refreshButton = new JButton("Refresh");
            refreshButton.setBackground(new Color(52, 152, 219));
            refreshButton.setForeground(Color.WHITE);
            refreshButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            refreshButton.setFocusPainted(false);
            refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            toolbar.add(searchLabel);
            toolbar.add(searchField);
            toolbar.add(Box.createHorizontalStrut(20));
            toolbar.add(refreshButton);
            
            add(toolbar, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }
        
        public void refreshData() {
            // Clear existing data
            tableModel.setRowCount(0);
            
            // This would integrate with Menu.displayParts() to get real data
            // For now, we'll add sample data
            Object[] sampleData1 = {1001, "Motherboard", 15, 299.99, "Hardware"};
            Object[] sampleData2 = {1002, "RAM 8GB", 3, 89.99, "Memory"};
            Object[] sampleData3 = {1003, "SSD 256GB", 20, 149.99, "Storage"};
            Object[] sampleData4 = {1004, "Graphics Card", 2, 599.99, "Hardware"};
            Object[] sampleData5 = {1005, "Power Supply", 8, 129.99, "Hardware"};
            tableModel.addRow(sampleData1);
            tableModel.addRow(sampleData2);
            tableModel.addRow(sampleData3);
            tableModel.addRow(sampleData4);
            tableModel.addRow(sampleData5);
        }
    }
}
