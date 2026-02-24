package com.library.ui;

import com.library.dao.BookDAO;
import com.library.model.Book;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

public class DashboardView extends JFrame {

    private JLabel lblTotalBooks;
    private JLabel lblIssuedBooks;
    private JLabel lblAvailableBooks;
    
    private JTextField txtSearch;
    private BookTableModel tableModel;
    private JTable tableBooks;
    
    // Header
    private JPanel headerPanel;
    private JButton btnThemeToggle;

    public DashboardView() {
        setTitle("Library Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ThemeManager.applyTheme(this); // Apply default theme
        initComponents();
        refreshData();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Header
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(ThemeManager.getPrimaryColor());
        headerPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        JLabel titleLabel = new JLabel("Library Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        btnThemeToggle = new JButton(ThemeManager.isDarkMode() ? "Light Mode" : "Dark Mode");
        btnThemeToggle.setFocusPainted(false);
        btnThemeToggle.setBackground(ThemeManager.getCardColor());
        btnThemeToggle.setForeground(ThemeManager.getForegroundColor());
        btnThemeToggle.addActionListener(e -> toggleTheme());
        
        // Center button vertically
        JPanel toggleWrapper = new JPanel(new GridBagLayout());
        toggleWrapper.setOpaque(false);
        toggleWrapper.add(btnThemeToggle);

        headerPanel.add(toggleWrapper, BorderLayout.EAST);

        add(headerPanel, BorderLayout.NORTH);

        // Main content area
        JPanel bodyPanel = new JPanel(new BorderLayout(20, 20));
        bodyPanel.setName("bodyPanel");
        bodyPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Statistics cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        
        lblTotalBooks = createStatLabel("0");
        JPanel card1 = createStatCard("Total Books", lblTotalBooks);
        
        lblIssuedBooks = createStatLabel("0");
        JPanel card2 = createStatCard("Issued Books", lblIssuedBooks);
        
        lblAvailableBooks = createStatLabel("0");
        JPanel card3 = createStatCard("Available Books", lblAvailableBooks);

        statsPanel.add(card1);
        statsPanel.add(card2);
        statsPanel.add(card3);

        bodyPanel.add(statsPanel, BorderLayout.NORTH);

        // Toolbar and table
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setName("contentPanel");

        // Toolbar
        JPanel toolbarPanel = new JPanel(new BorderLayout());
        toolbarPanel.setOpaque(false);
        toolbarPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actionsPanel.setOpaque(false);
        JButton btnAddBook = new JButton("Add Book");
        JButton btnIssueBook = new JButton("Issue Book");
        JButton btnReturnBook = new JButton("Return Book");

        btnAddBook.addActionListener(e -> new AddBookView(this).setVisible(true));
        btnIssueBook.addActionListener(e -> new IssueBookView(this).setVisible(true));
        btnReturnBook.addActionListener(e -> new ReturnBookView(this).setVisible(true));

        actionsPanel.add(btnAddBook);
        actionsPanel.add(Box.createHorizontalStrut(15));
        actionsPanel.add(btnIssueBook);
        actionsPanel.add(Box.createHorizontalStrut(15));
        actionsPanel.add(btnReturnBook);

        txtSearch = new JTextField(20) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(ThemeManager.isDarkMode() ? new Color(130, 135, 140) : new Color(140, 140, 140));
                    g2.setFont(getFont().deriveFont(Font.ITALIC));
                    FontMetrics fm = g2.getFontMetrics();
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString("Search...", 12, y); // Draw placeholder
                    g2.dispose();
                }
            }
        };

        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ThemeManager.styleTextField(txtSearch);
        txtSearch.setPreferredSize(new Dimension(400, txtSearch.getPreferredSize().height + 3));
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                performSearch();
            }
        });
        txtSearch.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                txtSearch.repaint();
            }
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                txtSearch.repaint();
            }
        });

        // Add search field
        actionsPanel.add(Box.createHorizontalStrut(15));
        actionsPanel.add(txtSearch);

        toolbarPanel.add(actionsPanel, BorderLayout.WEST);
        
        contentPanel.add(toolbarPanel, BorderLayout.NORTH);

        // Book table
        tableModel = new BookTableModel(null);
        tableBooks = new JTable(tableModel) {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.setColor(ThemeManager.isDarkMode() ? new Color(150, 150, 150) : new Color(120, 120, 120));
                    g2d.setFont(new Font("Segoe UI", Font.ITALIC, 20));
                    String text = "No books found matching the search.";
                    FontMetrics fm = g2d.getFontMetrics();
                    int x = (getWidth() - fm.stringWidth(text)) / 2;
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2d.drawString(text, x, y);
                }
            }
        };
        tableBooks.setFillsViewportHeight(true);
        ThemeManager.styleTable(tableBooks);

        // Set column widths
        if (tableBooks.getColumnModel().getColumnCount() > 0) {
            tableBooks.getColumnModel().getColumn(0).setPreferredWidth(120);   // Serial No
            tableBooks.getColumnModel().getColumn(0).setMaxWidth(180);
            tableBooks.getColumnModel().getColumn(1).setPreferredWidth(300);  // Book Name
            tableBooks.getColumnModel().getColumn(2).setPreferredWidth(200);  // Author
            tableBooks.getColumnModel().getColumn(3).setPreferredWidth(120);  // Total Copies
            tableBooks.getColumnModel().getColumn(4).setPreferredWidth(120);  // Available Copies
        }
        
        JScrollPane scrollPane = new JScrollPane(tableBooks);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(ThemeManager.getBackgroundColor());
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        bodyPanel.add(contentPanel, BorderLayout.CENTER);

        add(bodyPanel, BorderLayout.CENTER);
    }

    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 36));
        return label;
    }

    private JPanel createStatCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBorder(new EmptyBorder(20, 20, 20, 20));
        card.setBackground(ThemeManager.getCardColor());

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        titleLabel.setForeground(Color.GRAY);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        // Hover effect
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(ThemeManager.getPrimaryColor(), 2),
                    new EmptyBorder(18, 18, 18, 18)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBorder(new EmptyBorder(20, 20, 20, 20));
            }
        });

        return card;
    }

    private void toggleTheme() {
        ThemeManager.toggleTheme(this);
        
        // Refresh custom colors
        headerPanel.setBackground(ThemeManager.getPrimaryColor());
        btnThemeToggle.setText(ThemeManager.isDarkMode() ? "Light Mode" : "Dark Mode");
        ThemeManager.styleTable(tableBooks);
        
        // Refresh search field colors
        txtSearch.setBackground(ThemeManager.getCardColor());
        txtSearch.setForeground(ThemeManager.getForegroundColor());
        txtSearch.setCaretColor(ThemeManager.getForegroundColor());

        // Refresh background
        this.getContentPane().setBackground(ThemeManager.getBackgroundColor());
        Component[] comps = this.getContentPane().getComponents();
        for (Component c : comps) {
            if ("bodyPanel".equals(c.getName())) {
                c.setBackground(ThemeManager.getBackgroundColor());
                for (Component bc : ((JPanel)c).getComponents()) {
                    if ("contentPanel".equals(bc.getName())) {
                        bc.setBackground(ThemeManager.getBackgroundColor());
                    } else if (bc instanceof JPanel) {
                        bc.setBackground(ThemeManager.getBackgroundColor());
                    }
                }
            }
        }
        
        // Update scroll pane viewport
        Container parent = tableBooks.getParent();
        if (parent instanceof JViewport) {
            parent.setBackground(ThemeManager.getBackgroundColor());
        }

        // Update card colors
        updateCardColor(lblTotalBooks.getParent());
        updateCardColor(lblIssuedBooks.getParent());
        updateCardColor(lblAvailableBooks.getParent());
        
        // Update sub-panels
        Component[] bodyComps = this.getContentPane().getComponents();
        SwingUtilities.updateComponentTreeUI(this);
        repaint();
    }
    
    private void updateCardColor(Container parent) {
        if(parent instanceof JPanel && parent.getLayout() instanceof BorderLayout) {
            parent.setBackground(ThemeManager.getCardColor());
            for(Component c : parent.getComponents()){
                if(c instanceof JLabel && ((JLabel)c).getFont().getSize() == 36) {
                    c.setForeground(ThemeManager.getForegroundColor());
                }
            }
        }
    }

    public void refreshData() {
        txtSearch.setText("");
        new SwingWorker<DashboardData, Void>() {
            @Override
            protected DashboardData doInBackground() throws Exception {
                BookDAO dao = new BookDAO();
                DashboardData data = new DashboardData();
                data.books = dao.getAllBooks();
                data.totalRows = dao.getTotalBooksRow();
                data.availableCopies = dao.getAvailableBooksCount();
                int totalCopies = dao.getTotalBooksCopiesCount();
                data.issuedCopies = totalCopies - data.availableCopies;
                return data;
            }

            @Override
            protected void done() {
                try {
                    DashboardData data = get();
                    tableModel.setBooks(data.books);
                    lblTotalBooks.setText(String.valueOf(data.totalRows));
                    lblIssuedBooks.setText(String.valueOf(data.issuedCopies));
                    lblAvailableBooks.setText(String.valueOf(data.availableCopies));
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(DashboardView.this, "Error loading data.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void performSearch() {
        String searchText = txtSearch.getText().trim();
        new SwingWorker<List<Book>, Void>() {
            @Override
            protected List<Book> doInBackground() throws Exception {
                BookDAO dao = new BookDAO();
                if (searchText.isEmpty()) {
                    return dao.getAllBooks();
                } else {
                    return dao.searchBooks(searchText);
                }
            }

            @Override
            protected void done() {
                try {
                    List<Book> books = get();
                    tableModel.setBooks(books);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }.execute();
    }

    private static class DashboardData {
        List<Book> books;
        int totalRows;
        int issuedCopies;
        int availableCopies;
    }
}
