package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.List;
import model.Book;
import model.Library;
import persistence.JsonReader;
import persistence.JsonWriter;

/**
 * Represents the main graphical user interface for the library management system.
 * Allows the user to add books, view the library, filter books, and save/load library state.
 */
public class LibraryGuiApp extends JFrame {
    private Library library;             // the library being managed
    private JsonReader jsonReader;       // reader to load library data from file
    private JsonWriter jsonWriter;       // writer to save library data to file
    private JTable bookTable;            // table to display books in the library
    private BookTableModel tableModel;   // table model for managing book data

    /**
     * EFFECTS: initializes the library and sets up the main GUI window
     */
    public LibraryGuiApp() {
        library = new Library();
        jsonReader = new JsonReader("./data/library.json");
        jsonWriter = new JsonWriter("./data/library.json");
        initializeUI();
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
        JButton saveButton = new JButton(new SaveLibraryAction());
        JButton loadButton = new JButton(new LoadLibraryAction());
        JButton filterButton = new JButton(new FilterBooksAction());
        topPanel.add(addBookButton);
        topPanel.add(filterButton);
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
     * Represents the action to add a book to the library.
     */
    private class AddBookAction extends AbstractAction {
        /**
         * EFFECTS: constructs an action with the label "Add Book"
         */
        public AddBookAction() {
            super("Add Book");
        }

        /**
         * MODIFIES: library
         * EFFECTS: prompts the user to input book details and adds the book to the library;
         *          updates the table with the new book
         */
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
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(LibraryGuiApp.this, 
                        "Invalid input! Please enter valid details.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * Represents the action to filter finished books.
     */
    private class FilterBooksAction extends AbstractAction {
        /**
         * EFFECTS: constructs an action with the label "Filter Finished Books"
         */
        public FilterBooksAction() {
            super("Filter Finished Books");
        }

        /**
         * EFFECTS: displays a dialog listing books marked as finished;
         *          if no finished books exist, displays a corresponding message
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            List<String> finishedBooks = library.getReadBooks();
            String message = finishedBooks.isEmpty() ? 
                "No finished books." : String.join(", ", finishedBooks);
            JOptionPane.showMessageDialog(LibraryGuiApp.this, message, 
                "Finished Books", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Represents the action to save the library to a file.
     */
    private class SaveLibraryAction extends AbstractAction {
        /**
         * EFFECTS: constructs an action with the label "Save Library"
         */
        public SaveLibraryAction() {
            super("Save Library");
        }

        /**
         * MODIFIES: this
         * EFFECTS: saves the library state to a JSON file;
         *          displays a success or error message
         */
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
     * Represents the action to load the library from a file.
     */
    private class LoadLibraryAction extends AbstractAction {
        /**
         * EFFECTS: constructs an action with the label "Load Library"
         */
        public LoadLibraryAction() {
            super("Load Library");
        }

        /**
         * MODIFIES: library
         * EFFECTS: loads the library state from a JSON file;
         *          updates the table and displays a success or error message
         */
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
     * EFFECTS: starts the application
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryGuiApp().setVisible(true));
    }
}
