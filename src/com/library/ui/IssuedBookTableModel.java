package com.library.ui;

import com.library.model.IssuedBook;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class IssuedBookTableModel extends AbstractTableModel {
    private final String[] columnNames = {"Student Reg ID", "Student Name", "Serial No", "Book Name", "Issue Date", "Duration (Days)"};
    private List<IssuedBook> issuedBooks;

    public IssuedBookTableModel(List<IssuedBook> issuedBooks) {
        this.issuedBooks = issuedBooks;
    }

    public void setIssuedBooks(List<IssuedBook> issuedBooks) {
        this.issuedBooks = issuedBooks;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return issuedBooks == null ? 0 : issuedBooks.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        IssuedBook ib = issuedBooks.get(rowIndex);
        switch (columnIndex) {
            case 0: return ib.getStudentRegId();
            case 1: return ib.getStudentName();
            case 2: return ib.getSerialNo();
            case 3: return ib.getBookName();
            case 4: return ib.getIssueDate();
            case 5: return ib.getDurationDays();
            default: return null;
        }
    }
}
