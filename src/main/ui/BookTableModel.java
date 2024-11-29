package ui;

import javax.swing.table.AbstractTableModel;
import java.util.List;
import model.Book;

/**
 * Represents a table model for displaying books in the library.
 */
public class BookTableModel extends AbstractTableModel {
    private List<Book> books;                  // list of books to display
    private final String[] columnNames = {     // column names for the table
        "Title", "Author", "Pages", "Status"
    };

    // REQUIRES: books is not null
    // EFFECTS: constructs a table model with the given list of books
    public BookTableModel(List<Book> books) {
        this.books = books;
    }

    @Override
    public int getRowCount() {
        return books.size();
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
            case 0: return book.getTitle();
            case 1: return book.getAuthor();
            case 2: return book.getTotalPages();
            case 3: return book.isRead() ? "Finished" : "Not Finished";
            default: return null;
        }
    }

    // MODIFIES: this
    // EFFECTS: updates the table model with a new list of books
    public void updateData(List<Book> newBooks) {
        this.books = newBooks;
        fireTableDataChanged();
    }
}

