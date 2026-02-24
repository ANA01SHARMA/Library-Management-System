package com.library.dao;

import com.library.config.DatabaseConnection;
import com.library.model.IssuedBook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IssuedBookDAO {

    public void issueBook(IssuedBook issuedBook) throws SQLException, Exception {
        String countQuery = "SELECT available_copies FROM books WHERE serial_no = ?";
        String duplicateCheck = "SELECT COUNT(*) FROM issued_books WHERE student_reg_id = ? AND serial_no = ?";
        String insertIssue = "INSERT INTO issued_books (student_reg_id, student_name, serial_no, book_name, issue_date, duration_days) VALUES (?, ?, ?, ?, ?, ?)";
        String updateBook = "UPDATE books SET available_copies = available_copies - 1 WHERE serial_no = ?";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // Check availability
            try (PreparedStatement checkStmt = conn.prepareStatement(countQuery)) {
                checkStmt.setInt(1, issuedBook.getSerialNo());
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        int available = rs.getInt("available_copies");
                        if (available <= 0) {
                            throw new Exception("Book not available for issue (0 copies left).");
                        }
                    } else {
                        throw new Exception("Book not found.");
                    }
                }
            }

            // Check duplicate
            try (PreparedStatement dupStmt = conn.prepareStatement(duplicateCheck)) {
                dupStmt.setInt(1, issuedBook.getStudentRegId());
                dupStmt.setInt(2, issuedBook.getSerialNo());
                try (ResultSet rs = dupStmt.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        throw new Exception("Book is already issued to this student.");
                    }
                }
            }

            // Insert issue record
            try (PreparedStatement insertStmt = conn.prepareStatement(insertIssue)) {
                insertStmt.setInt(1, issuedBook.getStudentRegId());
                insertStmt.setString(2, issuedBook.getStudentName());
                insertStmt.setInt(3, issuedBook.getSerialNo());
                insertStmt.setString(4, issuedBook.getBookName());
                insertStmt.setDate(5, new java.sql.Date(System.currentTimeMillis())); // CURDATE()
                insertStmt.setInt(6, issuedBook.getDurationDays());
                insertStmt.executeUpdate();
            }

            // Update book available copies
            try (PreparedStatement updateStmt = conn.prepareStatement(updateBook)) {
                updateStmt.setInt(1, issuedBook.getSerialNo());
                updateStmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public void returnBook(int studentRegId, int serialNo) throws SQLException, Exception {
        String verifyIssue = "SELECT COUNT(*) FROM issued_books WHERE student_reg_id = ? AND serial_no = ?";
        String deleteIssue = "DELETE FROM issued_books WHERE student_reg_id = ? AND serial_no = ?";
        String updateBook = "UPDATE books SET available_copies = available_copies + 1 WHERE serial_no = ?";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // Verify
            try (PreparedStatement checkStmt = conn.prepareStatement(verifyIssue)) {
                checkStmt.setInt(1, studentRegId);
                checkStmt.setInt(2, serialNo);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (!rs.next() || rs.getInt(1) == 0) {
                        throw new Exception("Issue record not found for the given student and book.");
                    }
                }
            }

            // Delete issue
            try (PreparedStatement delStmt = conn.prepareStatement(deleteIssue)) {
                delStmt.setInt(1, studentRegId);
                delStmt.setInt(2, serialNo);
                delStmt.executeUpdate();
            }

            // Update book
            try (PreparedStatement updStmt = conn.prepareStatement(updateBook)) {
                updStmt.setInt(1, serialNo);
                updStmt.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<IssuedBook> getAllIssuedBooks() throws SQLException {
        String query = "SELECT * FROM issued_books ORDER BY issue_date DESC";
        List<IssuedBook> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                IssuedBook b = new IssuedBook();
                b.setStudentRegId(rs.getInt("student_reg_id"));
                b.setStudentName(rs.getString("student_name"));
                b.setSerialNo(rs.getInt("serial_no"));
                b.setBookName(rs.getString("book_name"));
                b.setIssueDate(rs.getDate("issue_date"));
                b.setDurationDays(rs.getInt("duration_days"));
                list.add(b);
            }
        }
        return list;
    }
}
