package com.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import java.util.Map;

import com.menudrive.Menu;
import com.menudrive.Menu.AuthResult;
import com.gui.styles.ModernStyle;

public class ServiceCenterGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    
    // Main panels
    private JPanel mainPanel;
    private ModernLoginPanel loginPanel;
    private ModernAdminDashboard adminDashboard;
    private ModernTechnicianDashboard technicianDashboard;
    private ModernCustomerDashboard customerDashboard;
    
    // Current user session
    private AuthResult currentUser;
    
    public ServiceCenterGUI() {
        initializeGUI();
        setupMainPanel();
        showLoginPanel();
    }
    
    private void initializeGUI() {
        setTitle("Service Center Management System - Professional Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setResizable(true);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Apply modern styling
        ModernStyle.applyModernWindowStyle(this);
        
        // Set application icon
        try {
            setIconImage(createApplicationIcon());
        } catch (Exception e) {
            // Use default icon if custom icon fails
        }
        
        // Add window listener for cleanup
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("Thank You For Using Service Center Management System!");
                System.exit(0);
            }
        });
    }
    
    private Image createApplicationIcon() {
        // Create a simple gear icon
        int size = 32;
        BufferedImage icon = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw gear shape
        g2d.setColor(new Color(41, 128, 185));
        g2d.fillOval(4, 4, size-8, size-8);
        g2d.setColor(Color.WHITE);
        g2d.fillOval(8, 8, size-16, size-16);
        g2d.setColor(new Color(41, 128, 185));
        g2d.fillOval(12, 12, size-24, size-24);
        
        g2d.dispose();
        return icon;
    }
    
    private void setupMainPanel() {
        mainPanel = new JPanel(new CardLayout());
        add(mainPanel, BorderLayout.CENTER);
        
        // Initialize all panels
        loginPanel = new ModernLoginPanel(this);
        adminDashboard = new ModernAdminDashboard(this);
        technicianDashboard = new ModernTechnicianDashboard(this);
        customerDashboard = new ModernCustomerDashboard(this);
        
        // Add panels to main panel
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(adminDashboard, "ADMIN");
        mainPanel.add(technicianDashboard, "TECHNICIAN");
        mainPanel.add(customerDashboard, "CUSTOMER");
    }
    
    public void showLoginPanel() {
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "LOGIN");
        currentUser = null;
    }
    
    public void showAdminDashboard(AuthResult user) {
        currentUser = user;
        adminDashboard.refreshData();
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "ADMIN");
    }
    
    public void showTechnicianDashboard(AuthResult user) {
        currentUser = user;
        technicianDashboard.refreshData();
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "TECHNICIAN");
    }
    
    public void showCustomerDashboard(AuthResult user) {
        currentUser = user;
        customerDashboard.refreshData();
        CardLayout layout = (CardLayout) mainPanel.getLayout();
        layout.show(mainPanel, "CUSTOMER");
    }
    
    public AuthResult getCurrentUser() {
        return currentUser;
    }
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            // Use default look and feel
            System.out.println("Using default look and feel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Set custom UI properties for better appearance
        UIManager.put("Button.background", new Color(52, 152, 219));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 12));
        
        SwingUtilities.invokeLater(() -> {
            new ServiceCenterGUI().setVisible(true);
        });
    }
}
