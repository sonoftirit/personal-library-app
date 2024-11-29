package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.ArrayList;
import java.util.List;

// Represents a library where you can see collection of books 
// you can add Books to Library or remove books from library 
// you can view all your books or read books only 
public class Library implements Writable {

    private List<Book> books;

    //EFFECTS: Initializes a new empty library
    public Library() {
        books = new ArrayList<>();
    }

    //REQUIRES: book is not null 
    //MODIFIES: this
    //EFFECTS: adds the given book to Library and logs the event
    public void addBook(Book book) {
        books.add(book);
        EventLog.getInstance().logEvent(new Event("Book added: " + book.getTitle()));
    }

    //REQUIRES: title is not null 
    //MODIFIES: this
    //EFFECTS: If a book with given title exists in the library
    //         removes it, logs the event, and returns true. Otherwise
    //         returns false
    public boolean removeBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                EventLog.getInstance().logEvent(new Event("Book removed: " + title));
                return books.remove(book);
            }
        }
        return false;
    }

    //REQUIRES: title is non-null
    //MODIFIES: none
    //EFFECTS: Returns the book with the given title if it exists, 
    //         otherwise returns null.
    public Book getBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    //REQUIRES: none
    //MODIFIES: none
    //EFFECTS: Returns a list of all books in the library.
    public List<Book> getListBooks() {
        return books;
    }

    //EFFETCS: returns the list of titles of all books in library 
    public List<String> getAllBookTitles() {
        List<String> bookTitles = new ArrayList<>();
        for (Book book : books) {
            bookTitles.add(book.getTitle());
        }
        return bookTitles;
    }

    //REQUIRES: none
    //MODIFIES: none
    //EFFECTS: Returns a list of titles of the books that have been read (isRead is true).
    public List<String> getReadBooks() {
        List<String> readBookTitles = new ArrayList<>();
        for (Book book : books) {
            if (book.isRead()) {
                readBookTitles.add(book.getTitle());
            }
        }
        return readBookTitles;
    }

    // EFFECTS: returns this library as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("books", booksToJson());
        return json;
    }
   
    // EFFECTS: returns books in this library as a JSON array
    private JSONArray booksToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Book book : books) {
            jsonArray.put(book.toJson());
        }
        return jsonArray;
    }

    // MODIFIES: this
    // EFFECTS: removes the book with the given title from the library
    //          if no such book exists, does nothing and logs the event
    public void removeBookByTitle(String title) {
        books.removeIf(book -> {
            boolean removed = book.getTitle().equalsIgnoreCase(title);
            if (removed) {
                EventLog.getInstance().logEvent(new Event("Book removed by title: " + title));
            }
            return removed;
        });
    }

    // MODIFIES: this
    // EFFECTS: marks the book with the given title as read
    //          if no such book exists, does nothing and logs the event
    public void markBookAsRead(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                book.setIsRead(true); // Assuming `setRead` is a method in your Book class
                EventLog.getInstance().logEvent(new Event("Book marked as read: " + title));
                return;
            }
        }
    }
}
