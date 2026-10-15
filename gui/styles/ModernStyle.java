package com.gui.styles;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.RenderingHints;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

/**
 * Modern styling system for the Service Management System
 * Provides consistent, professional UI components and styling
 */
public class ModernStyle {
    
    // Color Palette
    public static final Color PRIMARY_BLUE = new Color(52, 152, 219);
    public static final Color PRIMARY_DARK = new Color(41, 128, 185);
    public static final Color SECONDARY_GREEN = new Color(46, 204, 113);
    public static final Color WARNING_ORANGE = new Color(241, 196, 15);
    public static final Color DANGER_RED = new Color(231, 76, 60);
    public static final Color SUCCESS_GREEN = new Color(39, 174, 96);
    public static final Color INFO_PURPLE = new Color(155, 89, 182);
    
    public static final Color LIGHT_GRAY = new Color(236, 240, 241);
    public static final Color MEDIUM_GRAY = new Color(149, 165, 166);
    public static final Color DARK_GRAY = new Color(52, 73, 94);
    public static final Color WHITE = Color.WHITE;
    
    // Fonts
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font SUBHEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font TEXT_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    
    /**
     * Creates a modern styled button
     */
    public static JButton createModernButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(backgroundColor);
        button.setForeground(WHITE);
        button.setBorder(createRoundedBorder(backgroundColor, 8));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(120, 40));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
        
        return button;
    }
    
    /**
     * Creates a modern styled text field
     */
    public static JTextField createModernTextField(String placeholder) {
        JTextField field = new JTextField(20);
        field.setFont(TEXT_FONT);
        field.setBorder(createRoundedBorder(MEDIUM_GRAY, 6));
        field.setBackground(WHITE);
        field.setPreferredSize(new Dimension(250, 35));
        
        // Placeholder effect
        if (!placeholder.isEmpty()) {
            field.setText(placeholder);
            field.setForeground(MEDIUM_GRAY);
            field.addFocusListener(new java.awt.event.FocusAdapter() {
                public void focusGained(java.awt.event.FocusEvent evt) {
                    if (field.getText().equals(placeholder)) {
                        field.setText("");
                        field.setForeground(Color.BLACK);
                    }
                }
                public void focusLost(java.awt.event.FocusEvent evt) {
                    if (field.getText().isEmpty()) {
                        field.setText(placeholder);
                        field.setForeground(MEDIUM_GRAY);
                    }
                }
            });
        }
        
        return field;
    }
    
    /**
     * Creates a modern styled password field
     */
    public static JPasswordField createModernPasswordField() {
        JPasswordField field = new JPasswordField(20);
        field.setFont(TEXT_FONT);
        field.setBorder(createRoundedBorder(MEDIUM_GRAY, 6));
        field.setBackground(WHITE);
        field.setPreferredSize(new Dimension(250, 35));
        field.setEchoChar('•');
        return field;
    }
    
    /**
     * Creates a modern styled combo box
     */
    public static JComboBox<String> createModernComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(TEXT_FONT);
        combo.setBorder(createRoundedBorder(MEDIUM_GRAY, 6));
        combo.setBackground(WHITE);
        combo.setPreferredSize(new Dimension(250, 35));
        return combo;
    }
    
    /**
     * Creates a modern styled text area
     */
    public static JTextArea createModernTextArea(int rows, int columns) {
        JTextArea area = new JTextArea(rows, columns);
        area.setFont(TEXT_FONT);
        area.setBorder(createRoundedBorder(MEDIUM_GRAY, 6));
        area.setBackground(WHITE);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }
    
    /**
     * Creates a modern styled table
     */
    public static JTable createModernTable(String[] columns) {
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        table.setFont(TEXT_FONT);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setGridColor(LIGHT_GRAY);
        table.setShowGrid(true);
        table.setIntercellSpacing(new Dimension(0, 0));
        
        // Header styling
        table.getTableHeader().setFont(LABEL_FONT);
        table.getTableHeader().setBackground(PRIMARY_BLUE);
        table.getTableHeader().setForeground(WHITE);
        table.getTableHeader().setReorderingAllowed(false);
        
        return table;
    }
    
    /**
     * Creates a modern styled panel with rounded corners
     */
    public static JPanel createModernPanel(Color backgroundColor) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(backgroundColor);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(createRoundedBorder(LIGHT_GRAY, 10));
        return panel;
    }
    
    /**
     * Creates a modern styled card panel
     */
    public static JPanel createCardPanel() {
        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        return card;
    }
    
    /**
     * Creates a modern styled label
     */
    public static JLabel createModernLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }
    
    /**
     * Creates a rounded border
     */
    public static Border createRoundedBorder(Color color, int radius) {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        );
    }
    
    /**
     * Creates a modern styled scroll pane
     */
    public static JScrollPane createModernScrollPane(Component component) {
        JScrollPane scrollPane = new JScrollPane(component);
        scrollPane.setBorder(null);
        scrollPane.setBackground(WHITE);
        scrollPane.getViewport().setBackground(WHITE);
        
        // Custom scrollbar styling
        JScrollBar scrollBar = scrollPane.getVerticalScrollBar();
        scrollBar.setBackground(LIGHT_GRAY);
        scrollBar.setForeground(PRIMARY_BLUE);
        scrollBar.setPreferredSize(new Dimension(12, 0));
        
        return scrollPane;
    }
    
    /**
     * Creates a modern styled tabbed pane
     */
    public static JTabbedPane createModernTabbedPane() {
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(LABEL_FONT);
        tabbedPane.setBackground(WHITE);
        tabbedPane.setForeground(DARK_GRAY);
        tabbedPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Custom tab styling
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected void paintTabBackground(Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (isSelected) {
                    g2.setColor(PRIMARY_BLUE);
                } else {
                    g2.setColor(LIGHT_GRAY);
                }
                
                g2.fillRoundRect(x, y, w, h, 8, 8);
                g2.dispose();
            }
            
            @Override
            protected void paintTabBorder(Graphics g, int tabPlacement, int tabIndex, int x, int y, int w, int h, boolean isSelected) {
                // No border for modern look
            }
        });
        
        return tabbedPane;
    }
    
    /**
     * Creates a modern styled progress bar
     */
    public static JProgressBar createModernProgressBar() {
        JProgressBar progressBar = new JProgressBar();
        progressBar.setBackground(LIGHT_GRAY);
        progressBar.setForeground(PRIMARY_BLUE);
        progressBar.setStringPainted(true);
        progressBar.setFont(TEXT_FONT);
        return progressBar;
    }
    
    /**
     * Creates a modern styled separator
     */
    public static JSeparator createModernSeparator() {
        JSeparator separator = new JSeparator();
        separator.setBackground(LIGHT_GRAY);
        separator.setForeground(LIGHT_GRAY);
        separator.setPreferredSize(new Dimension(0, 1));
        return separator;
    }
    
    /**
     * Applies modern styling to a window
     */
    public static void applyModernWindowStyle(JFrame frame) {
        frame.getContentPane().setBackground(LIGHT_GRAY);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Set application icon if available
        try {
            frame.setIconImage(createApplicationIcon());
        } catch (Exception e) {
            // Use default icon
        }
    }
    
    /**
     * Creates a simple application icon
     */
    private static Image createApplicationIcon() {
        int size = 32;
        java.awt.image.BufferedImage icon = new java.awt.image.BufferedImage(size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw gear shape
        g2d.setColor(PRIMARY_BLUE);
        g2d.fillOval(4, 4, size-8, size-8);
        g2d.setColor(WHITE);
        g2d.fillOval(8, 8, size-16, size-16);
        g2d.setColor(PRIMARY_BLUE);
        g2d.fillOval(12, 12, size-24, size-24);
        
        g2d.dispose();
        return icon;
    }
    
    /**
     * Creates a modern styled header panel
     */
    public static JPanel createHeaderPanel(String title, String subtitle) {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY_BLUE);
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = createModernLabel(title, HEADER_FONT, WHITE);
        JLabel subtitleLabel = createModernLabel(subtitle, TEXT_FONT, new Color(200, 200, 200));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.CENTER);
        titlePanel.add(subtitleLabel, BorderLayout.SOUTH);
        
        header.add(titlePanel, BorderLayout.CENTER);
        return header;
    }
    
    /**
     * Creates a modern styled footer panel
     */
    public static JPanel createFooterPanel() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(DARK_GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel copyrightLabel = createModernLabel("© 2024 Service Management System", TEXT_FONT, new Color(200, 200, 200));
        footer.add(copyrightLabel, BorderLayout.EAST);
        
        return footer;
    }
}
