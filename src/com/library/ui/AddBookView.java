package com.library.ui;

import com.library.dao.BookDAO;
import com.library.model.Book;

import javax.swing.*;
import java.awt.*;

public class AddBookView extends JFrame {

    private JTextField txtSerialNo;
    private JTextField txtName;
    private JTextField txtAuthor;
    private JTextField txtTotalCopies;
    private JButton btnSave;
    private JButton btnCancel;
    private DashboardView parentDashboard;

    public AddBookView(DashboardView parentDashboard) {
        this.parentDashboard = parentDashboard;
        setTitle("Add New Book");
        setSize(500, 320);
        setLocationRelativeTo(parentDashboard);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        
        initComponents();
        ThemeManager.applyTheme(this);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 5, 6, 5);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        mainPanel.add(new JLabel("Serial No:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtSerialNo = new JTextField();
        txtSerialNo.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtSerialNo);
        mainPanel.add(txtSerialNo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        mainPanel.add(new JLabel("Book Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtName = new JTextField();
        txtName.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtName);
        mainPanel.add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        mainPanel.add(new JLabel("Author:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtAuthor = new JTextField();
        txtAuthor.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtAuthor);
        mainPanel.add(txtAuthor, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        mainPanel.add(new JLabel("Total Copies:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtTotalCopies = new JTextField();
        txtTotalCopies.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtTotalCopies);
        mainPanel.add(txtTotalCopies, gbc);

        btnSave = new JButton("Save Book");
        btnCancel = new JButton("Cancel");

        btnSave.addActionListener(e -> saveBook());
        btnCancel.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSave);

        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.7;
        mainPanel.add(buttonPanel, gbc);

        JPanel mainWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        mainWrapper.add(mainPanel);

        add(mainWrapper, BorderLayout.CENTER);
    }

    private void saveBook() {
        String serialStr = txtSerialNo.getText().trim();
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String copiesStr = txtTotalCopies.getText().trim();

        if (serialStr.isEmpty() || name.isEmpty() || author.isEmpty() || copiesStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int serialNo;
        int totalCopies;
        try {
            serialNo = Integer.parseInt(serialStr);
            totalCopies = Integer.parseInt(copiesStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Serial No and Total Copies must be valid numbers.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (totalCopies <= 0) {
            JOptionPane.showMessageDialog(this, "Total Copies must be greater than 0.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Book book = new Book(serialNo, name, author, totalCopies, totalCopies);

        btnSave.setEnabled(false);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                BookDAO dao = new BookDAO();
                dao.addBook(book);
                return null;
            }

            @Override
            protected void done() {
                btnSave.setEnabled(true);
                try {
                    get(); // This will throw exception if doInBackground failed
                    JOptionPane.showMessageDialog(AddBookView.this, "Book added successfully!");
                    if (parentDashboard != null) {
                        parentDashboard.refreshData();
                    }
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(AddBookView.this, "Error adding book: " + ex.getCause().getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}
