package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.List;
import model.Book;
import model.Library;
import model.Event;
import model.EventLog;
import persistence.JsonReader;
import persistence.JsonWriter;

/**
 * Represents the main graphical user interface for the library management system.
 * Integrates event logging for all user actions.
 */
public class LibraryGuiApp extends JFrame {
    private Library library; // the library being managed
    private JsonReader jsonReader; // reader to load library data from file
    private JsonWriter jsonWriter; // writer to save library data to file
    private JTable bookTable; // table to display books in the library
    private BookTableModel tableModel; // table model for managing book data

    /**
     * EFFECTS: initializes the library and sets up the main GUI window
     */
    public LibraryGuiApp() {
        library = new Library();
        jsonReader = new JsonReader("./data/library.json");
        jsonWriter = new JsonWriter("./data/library.json");
        initializeUI();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                printLog();
                System.exit(0);
            }
        });
    }

    /**
     * MODIFIES: this
     * EFFECTS: sets up the main UI components, including buttons and table
     */
    private void initializeUI() {
        setTitle("Personal Library Management");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel for buttons
        JPanel topPanel = new JPanel();
        JButton addBookButton = new JButton(new AddBookAction());
        JButton removeBookButton = new JButton(new RemoveBookAction());
        JButton markAsReadButton = new JButton(new MarkAsReadAction());
        JButton viewReadBooksButton = new JButton(new ViewReadBooksAction());
        JButton saveButton = new JButton(new SaveLibraryAction());
        JButton loadButton = new JButton(new LoadLibraryAction());
        topPanel.add(addBookButton);
        topPanel.add(removeBookButton);
        topPanel.add(markAsReadButton);
        topPanel.add(viewReadBooksButton);
        topPanel.add(saveButton);
        topPanel.add(loadButton);

        // Table for displaying books
        tableModel = new BookTableModel(library.getListBooks());
        bookTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Add components to the frame
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * EFFECTS: Represents the action to add a book to the library.
     */
    private class AddBookAction extends AbstractAction {
        public AddBookAction() {
            super("Add Book");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            JTextField titleField = new JTextField();
            JTextField authorField = new JTextField();
            JTextField pagesField = new JTextField();
            Object[] fields = {
                    "Title:", titleField,
                    "Author:", authorField,
                    "Total Pages:", pagesField
            };
            int option = JOptionPane.showConfirmDialog(
                    LibraryGuiApp.this, fields, "Add a New Book", JOptionPane.OK_CANCEL_OPTION);

            if (option == JOptionPane.OK_OPTION) {
                try {
                    String title = titleField.getText();
                    String author = authorField.getText();
                    int pages = Integer.parseInt(pagesField.getText());
                    Book book = new Book(title, author, pages);
                    library.addBook(book);
                    tableModel.updateData(library.getListBooks());
                    JOptionPane.showMessageDialog(LibraryGuiApp.this,
                            "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(LibraryGuiApp.this,
                            "Invalid input! Please enter valid details.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * EFFECTS: Represents the action to remove a book from the library.
     */
    private class RemoveBookAction extends AbstractAction {
        public RemoveBookAction() {
            super("Remove Book");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = bookTable.getSelectedRow(); // Get the selected row
            if (selectedRow != -1) {
                String bookTitle = (String) tableModel.getValueAt(selectedRow, 0); // Get the book title
                library.removeBookByTitle(bookTitle); // Remove the book from the library
                tableModel.updateData(library.getListBooks()); // Update the table
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Book removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "No book selected! Please select a book to remove.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * EFFECTS: Represents the action to mark a book as read.
     */
    private class MarkAsReadAction extends AbstractAction {
        public MarkAsReadAction() {
            super("Mark as Read");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = bookTable.getSelectedRow(); // Get the selected row
            if (selectedRow != -1) {
                String bookTitle = (String) tableModel.getValueAt(selectedRow, 0); // Get the book title
                library.markBookAsRead(bookTitle); // Mark the book as read
                tableModel.updateData(library.getListBooks()); // Update the table
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Book marked as read!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "No book selected! Please select a book to mark as read.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * EFFECTS: Represents the action to view all books marked as read.
     */
    private class ViewReadBooksAction extends AbstractAction {
        public ViewReadBooksAction() {
            super("View Read Books");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            List<String> readBooks = library.getReadBooks(); // Get read books
            String message = readBooks.isEmpty() ? "No books marked as read." : String.join(", ", readBooks);
            JOptionPane.showMessageDialog(LibraryGuiApp.this, message,
                    "Read Books", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * EFFECTS: Represents the action to save the library to a file.
     */
    private class SaveLibraryAction extends AbstractAction {
        public SaveLibraryAction() {
            super("Save Library");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                jsonWriter.open();
                jsonWriter.write(library);
                jsonWriter.close();
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Library saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Error saving library!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * EFFECTS Represents the action to load the library from a file.
     */
    private class LoadLibraryAction extends AbstractAction {
        public LoadLibraryAction() {
            super("Load Library");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                library = jsonReader.read();
                tableModel.updateData(library.getListBooks());
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Library loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(LibraryGuiApp.this,
                        "Error loading library!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * EFFECTS: Prints all logged events to the console.
     */
    private void printLog() {
        System.out.println("Event Log:");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event.toString());
        }
    }

    //EFFECTS: runs the main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryGuiApp().setVisible(true));
    }
}
