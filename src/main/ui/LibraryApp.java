package ui;

import model.Book;
import model.Library;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

// Represents a console-based application for managing a personal library,
// allowing the user to add, view, and remove books, 
// as well as manage reading sessions and save/load the library.
public class LibraryApp {
    private static final String JSON_STORE = "./data/library.json";
    private Library library;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private Scanner input;

    // EFFECTS: runs the library application
    public LibraryApp() {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runLibrary();
    }

    // MODIFIES: this
    // EFFECTS: processes user input
    private void runLibrary() {
        boolean keepGoing = true;
        String command;

        init();

        while (keepGoing) {
            displayMenu();
            command = input.next().toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: initializes the library and scanner
    private void init() {
        library = new Library();
        input = new Scanner(System.in);
    }

    // EFFECTS: displays the menu of options to the user
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\ta -> add a book");
        System.out.println("\tv -> view all books");
        System.out.println("\tr -> remove a book");
        System.out.println("\tl -> view read books");
        System.out.println("\ts -> add a reading session");
        System.out.println("\tm -> view total minutes read for a book");
        System.out.println("\tp -> view last page read for a book");
        System.out.println("\tsave -> save library to file");
        System.out.println("\tload -> load library from file");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    @SuppressWarnings("methodlength")
    private void processCommand(String command) {
        switch (command) {
            case "a":
                doAddBook();
                break;
            case "v":
                doViewBooks();
                break;
            case "r":
                doRemoveBook();
                break;
            case "l":
                doViewReadBooks();
                break;
            case "s":
                doAddReadingSession();
                break;
            case "m":
                doViewTotalMinutesRead();
                break;
            case "p":
                doViewLastPageRead();
                break;
            case "save":
                saveLibrary();
                break;
            case "load":
                loadLibrary();
                break;
            default:
                System.out.println("Selection not valid...");
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a book to the library
    private void doAddBook() {
        System.out.print("Enter the title of the book: ");
        String title = input.next();
        System.out.print("Enter the author of the book: ");
        String author = input.next();
        System.out.print("Enter the total number of pages in the book: ");
        int totalPages = input.nextInt();

        Book book = new Book(title, author, totalPages);
        library.addBook(book);
        System.out.println("Book added to the library.");
    }

    // EFFECTS: displays all books in the library
    private void doViewBooks() {
        List<String> bookTitles = library.getAllBookTitles();
        if (bookTitles.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the library:");
            for (String title : bookTitles) {
                System.out.println(title);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: removes a book from the library
    private void doRemoveBook() {
        System.out.print("Enter the title of the book to remove: ");
        String title = input.next();
        if (library.removeBook(title)) {
            System.out.println("Book removed from the library.");
        } else {
            System.out.println("Book not found in the library.");
        }
    }

    // EFFECTS: displays all books that have been marked as read
    private void doViewReadBooks() {
        List<String> readBooks = library.getReadBooks();
        if (readBooks.isEmpty()) {
            System.out.println("No books have been marked as read.");
        } else {
            System.out.println("Read Books:");
            for (String title : readBooks) {
                System.out.println(title);
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a reading session for a selected book
    @SuppressWarnings("methodlength")
    private void doAddReadingSession() {
        System.out.print("Enter the title of the book to add a reading session for: ");
        String title = input.next();
        Book book = library.getBookByTitle(title);

        if (book == null) {
            System.out.println("Book not found in the library.");
            return;
        }

        System.out.print("Enter the number of minutes read: ");
        int minutesRead = input.nextInt();
        System.out.print("Enter the last page read: ");
        int lastPageRead = input.nextInt();
        
        if (minutesRead > 0 && lastPageRead > 0 && lastPageRead <= book.getTotalPages() 
                && (book.getReadingSessions().isEmpty() || lastPageRead 
                >= book.getReadingSessions().get(book.getReadingSessions().size() - 1).getLastPageRead())) {

            book.addReadingSession(minutesRead, lastPageRead);
            System.out.println("Reading session added.");
            if (book.isRead()) {
                System.out.println("Congratulations! You've finished reading the book.");
            }
        } else {
            System.out.println("Invalid input for the reading session.");
        }
    }

    // EFFECTS: displays the total minutes read for a selected book
    private void doViewTotalMinutesRead() {
        System.out.print("Enter the title of the book: ");
        String title = input.next();
        Book book = library.getBookByTitle(title);

        if (book != null) {
            int totalMinutes = book.getTotalMinutesRead();
            System.out.println("Total minutes read: " + totalMinutes);
        } else {
            System.out.println("Book not found in the library.");
        }
    }

    // EFFECTS: displays the last page read for a selected book
    private void doViewLastPageRead() {
        System.out.print("Enter the title of the book: ");
        String title = input.next();
        Book book = library.getBookByTitle(title);

        if (book != null && !book.getReadingSessions().isEmpty()) {
            int lastPageRead = book.getReadingSessions()
                    .get(book.getReadingSessions().size() - 1).getLastPageRead();
            System.out.println("Last page read: " + lastPageRead);
        } else if (book == null) {
            System.out.println("Book not found in the library.");
        } else {
            System.out.println("No reading sessions recorded for this book.");
        }
    }

        // MODIFIES: this
    // EFFECTS: saves the library to file
    private void saveLibrary() {
        try {
            jsonWriter.open();
            jsonWriter.write(library);
            jsonWriter.close();
            System.out.println("Saved library to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads library from file
    private void loadLibrary() {
        try {
            library = jsonReader.read();
            System.out.println("Loaded library from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
