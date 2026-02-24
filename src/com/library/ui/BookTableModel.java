package com.library.ui;

import com.library.model.Book;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class BookTableModel extends AbstractTableModel {
    private final String[] columnNames = {"Serial No", "Book Name", "Author", "Total Copies", "Available Copies"};
    private List<Book> books;

    public BookTableModel(List<Book> books) {
        this.books = books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return books == null ? 0 : books.size();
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
        Book book = books.get(rowIndex);
        switch (columnIndex) {
            case 0: return book.getSerialNo();
            case 1: return book.getName();
            case 2: return book.getAuthor();
            case 3: return book.getTotalCopies();
            case 4: return book.getAvailableCopies();
            default: return null;
        }
    }
}
