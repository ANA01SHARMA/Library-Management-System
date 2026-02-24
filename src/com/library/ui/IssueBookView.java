package com.library.ui;

import com.library.dao.BookDAO;
import com.library.dao.IssuedBookDAO;
import com.library.model.Book;
import com.library.model.IssuedBook;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

public class IssueBookView extends JFrame {

    private JTextField txtStudentId;
    private JTextField txtStudentName;
    private JTextField txtBookSerialNo;
    private JTextField txtBookName;
    private JTextField txtDuration;
    private JButton btnIssue;
    private JTable tableHistory;
    private IssuedBookTableModel tableModel;
    private DashboardView parentDashboard;

    public IssueBookView(DashboardView parentDashboard) {
        this.parentDashboard = parentDashboard;
        setTitle("Issue Book");
        setSize(1350, 600);
        setLocationRelativeTo(parentDashboard);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents();
        ThemeManager.applyTheme(this);
        refreshHistory();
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

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Duration (Days):"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        txtDuration = new JTextField();
        txtDuration.setPreferredSize(new Dimension(300, 32));
        ThemeManager.styleTextField(txtDuration);
        formPanel.add(txtDuration, gbc);

        gbc.gridx = 1; gbc.gridy = 5; gbc.weightx = 0.7;
        btnIssue = new JButton("Issue Book");
        formPanel.add(btnIssue, gbc);

        txtBookSerialNo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                fetchBookName();
            }
        });

        btnIssue.addActionListener(e -> issueBook());

        JPanel formWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        formWrapper.add(formPanel);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 0));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        mainPanel.add(formWrapper, BorderLayout.WEST);

        tableModel = new IssuedBookTableModel(null);
        tableHistory = new JTable(tableModel);
        ThemeManager.styleTable(tableHistory);
        JScrollPane scrollPane = new JScrollPane(tableHistory);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Currently Issued Books"));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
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

    private void issueBook() {
        String studentIdStr = txtStudentId.getText().trim();
        String studentName = txtStudentName.getText().trim();
        String serialStr = txtBookSerialNo.getText().trim();
        String durationStr = txtDuration.getText().trim();
        String bookName = txtBookName.getText().trim();

        if (studentIdStr.isEmpty() || studentName.isEmpty() || serialStr.isEmpty() || durationStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (bookName.isEmpty() || bookName.equals("Not Found") || bookName.equals("Error")) {
            JOptionPane.showMessageDialog(this, "Valid Book Serial No is required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int studentRegId = Integer.parseInt(studentIdStr);
            int serialNo = Integer.parseInt(serialStr);
            int durationDays = Integer.parseInt(durationStr);

            btnIssue.setEnabled(false);
            IssuedBook issuedBook = new IssuedBook();
            issuedBook.setStudentRegId(studentRegId);
            issuedBook.setStudentName(studentName);
            issuedBook.setSerialNo(serialNo);
            issuedBook.setBookName(bookName);
            issuedBook.setDurationDays(durationDays);

            new SwingWorker<Void, Void>() {
                @Override
                protected Void doInBackground() throws Exception {
                    IssuedBookDAO dao = new IssuedBookDAO();
                    dao.issueBook(issuedBook);
                    return null;
                }

                @Override
                protected void done() {
                    btnIssue.setEnabled(true);
                    try {
                        get();
                        JOptionPane.showMessageDialog(IssueBookView.this, "Book Issued Successfully!");
                        if (parentDashboard != null) {
                            parentDashboard.refreshData();
                        }
                        refreshHistory();
                        txtStudentId.setText("");
                        txtStudentName.setText("");
                        txtBookSerialNo.setText("");
                        txtBookName.setText("");
                        txtDuration.setText("");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(IssueBookView.this, "Error: " + ex.getCause().getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }.execute();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID, Book Serial No, and Duration must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshHistory() {
        new SwingWorker<List<IssuedBook>, Void>() {
            @Override
            protected List<IssuedBook> doInBackground() throws Exception {
                IssuedBookDAO dao = new IssuedBookDAO();
                return dao.getAllIssuedBooks();
            }

            @Override
            protected void done() {
                try {
                    List<IssuedBook> list = get();
                    tableModel.setIssuedBooks(list);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }.execute();
    }
}
