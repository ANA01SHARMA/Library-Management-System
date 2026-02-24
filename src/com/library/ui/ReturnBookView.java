package com.library.ui;

import com.library.dao.BookDAO;
import com.library.dao.IssuedBookDAO;
import com.library.model.Book;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ReturnBookView extends JFrame {

    private JTextField txtStudentId;
    private JTextField txtStudentName;
    private JTextField txtBookSerialNo;
    private JTextField txtBookName;
    private JButton btnReturn;
    private DashboardView parentDashboard;

    public ReturnBookView(DashboardView parentDashboard) {
        this.parentDashboard = parentDashboard;
        setTitle("Return Book");
        setSize(500, 300);
        setLocationRelativeTo(parentDashboard);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        initComponents();
        ThemeManager.applyTheme(this);
    }

    private void initComponents() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 5, 6, 5);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Student Reg ID:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtStudentId = new JTextField();
        txtStudentId.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtStudentId);
        formPanel.add(txtStudentId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Student Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtStudentName = new JTextField();
        txtStudentName.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtStudentName);
        formPanel.add(txtStudentName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Book Serial No:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtBookSerialNo = new JTextField();
        txtBookSerialNo.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtBookSerialNo);
        formPanel.add(txtBookSerialNo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Book Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtBookName = new JTextField();
        txtBookName.setPreferredSize(new Dimension(300, 32));
        txtBookName.setEditable(false);
        ThemeManager.styleTextField(txtBookName);
        formPanel.add(txtBookName, gbc);

        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.7;
        btnReturn = new JButton("Return Book");
        formPanel.add(btnReturn, gbc);

        txtBookSerialNo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                fetchBookName();
            }
        });

        btnReturn.addActionListener(e -> returnBook());

        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formWrapper.add(formPanel);

        add(formWrapper, BorderLayout.CENTER);
    }

    private void fetchBookName() {
        String serialStr = txtBookSerialNo.getText().trim();
        if (serialStr.isEmpty()) {
            txtBookName.setText("");
            return;
        }

        try {
            int serialNo = Integer.parseInt(serialStr);
            new SwingWorker<Book, Void>() {
                @Override
                protected Book doInBackground() throws Exception {
                    BookDAO dao = new BookDAO();
                    return dao.getBookBySerialNo(serialNo);
                }

                @Override
                protected void done() {
                    try {
                        Book book = get();
                        if (book != null) {
                            txtBookName.setText(book.getName());
                        } else {
                            txtBookName.setText("Not Found");
                        }
                    } catch (Exception ex) {
                        txtBookName.setText("Error");
                    }
                }
            }.execute();
        } catch (NumberFormatException e) {
            txtBookName.setText("");
        }
    }

    private void returnBook() {
        String studentIdStr = txtStudentId.getText().trim();
        String studentName = txtStudentName.getText().trim();
        String serialStr = txtBookSerialNo.getText().trim();

        if (studentIdStr.isEmpty() || studentName.isEmpty() || serialStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int studentRegId = Integer.parseInt(studentIdStr);
            int serialNo = Integer.parseInt(serialStr);

            btnReturn.setEnabled(false);
            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    IssuedBookDAO dao = new IssuedBookDAO();
                    dao.returnBook(studentRegId, serialNo);
                    return null;
                }

                @Override
                protected void done() {
                    btnReturn.setEnabled(true);
                    try {
                        get();
                        JOptionPane.showMessageDialog(ReturnBookView.this, "Book Returned Successfully!");
                        if (parentDashboard != null) {
                            parentDashboard.refreshData();
                        }
                        dispose();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(ReturnBookView.this, "Error: " + ex.getCause().getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }.execute();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID and Book Serial No must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
