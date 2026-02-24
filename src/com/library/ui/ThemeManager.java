package com.library.ui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class ThemeManager {
    private static boolean isDarkMode = false;

    public static final Color LIGHT_BG = new Color(245, 247, 250);
    public static final Color LIGHT_FG = new Color(33, 37, 41);
    public static final Color LIGHT_CARD = Color.WHITE;
    public static final Color LIGHT_PRIMARY = new Color(67, 97, 238);

    public static final Color DARK_BG = new Color(30, 32, 35);
    public static final Color DARK_FG = new Color(220, 225, 230);
    public static final Color DARK_CARD = new Color(42, 45, 49);
    public static final Color DARK_PRIMARY = new Color(97, 122, 246);

    public static void toggleTheme(JFrame frame) {
        isDarkMode = !isDarkMode;
        applyTheme(frame);
    }

    public static void applyTheme(Window window) {
        Color bg = isDarkMode ? DARK_BG : LIGHT_BG;
        Color fg = isDarkMode ? DARK_FG : LIGHT_FG;
        Color card = isDarkMode ? DARK_CARD : LIGHT_CARD;
        Color primary = isDarkMode ? DARK_PRIMARY : LIGHT_PRIMARY;

        UIManager.put("Panel.background", bg);
        UIManager.put("OptionPane.background", bg);
        UIManager.put("OptionPane.messageForeground", fg);
        UIManager.put("Label.foreground", fg);
        UIManager.put("Button.background", primary);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("Button.margin", new Insets(8, 20, 8, 20));

        UIManager.put("TextField.background", card);
        UIManager.put("TextField.foreground", fg);
        UIManager.put("TextField.caretForeground", fg);
        UIManager.put("Table.background", card);
        UIManager.put("Table.foreground", fg);
        UIManager.put("Table.gridColor", isDarkMode ? new Color(55, 60, 65) : new Color(200, 200, 200));
        UIManager.put("TableHeader.background", primary);
        UIManager.put("TableHeader.foreground", Color.WHITE);
        UIManager.put("TitledBorder.titleColor", fg);
        UIManager.put("ScrollPane.background", bg);
        UIManager.put("Viewport.background", bg);

        if (window != null) {
            SwingUtilities.updateComponentTreeUI(window);
        }
    }

    public static boolean isDarkMode() {
        return isDarkMode;
    }

    public static Color getBackgroundColor() {
        return isDarkMode ? DARK_BG : LIGHT_BG;
    }

    public static Color getForegroundColor() {
        return isDarkMode ? DARK_FG : LIGHT_FG;
    }

    public static Color getCardColor() {
        return isDarkMode ? DARK_CARD : LIGHT_CARD;
    }

    public static Color getPrimaryColor() {
        return isDarkMode ? DARK_PRIMARY : LIGHT_PRIMARY;
    }

    public static void styleTextField(JTextField textField) {
        Color borderColor = isDarkMode ? new Color(80, 85, 90) : new Color(200, 205, 210);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 2),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));
    }

    public static void styleTable(JTable table) {
        table.setRowHeight(40);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setShowGrid(true);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setIntercellSpacing(new Dimension(1, 1));
        table.setBackground(ThemeManager.getBackgroundColor());
        table.setForeground(ThemeManager.getForegroundColor());

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 15));
        header.setPreferredSize(new Dimension(header.getWidth(), 45));

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10)); // Indent text
                }

                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(ThemeManager.getCardColor());
                    } else {
                        c.setBackground(ThemeManager.isDarkMode() ? new Color(36, 38, 42) : new Color(240, 240, 245));
                    }
                    c.setForeground(ThemeManager.getForegroundColor());
                } else {
                    c.setBackground(ThemeManager.getPrimaryColor());
                    c.setForeground(Color.WHITE);
                }
                return c;
            }
        };
        table.setDefaultRenderer(Object.class, renderer);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(ThemeManager.getPrimaryColor());
                c.setForeground(Color.WHITE);
                c.setFont(new Font("Segoe UI", Font.BOLD, 15));
                if (c instanceof JLabel) {
                    ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                    ((JLabel) c).setHorizontalAlignment(SwingConstants.LEFT);
                }
                return c;
            }
        };
        table.getTableHeader().setDefaultRenderer(headerRenderer);
    }

}

