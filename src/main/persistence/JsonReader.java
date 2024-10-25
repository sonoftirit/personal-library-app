package persistence;

import model.Book;
import model.Library;
import org.json.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

// Represents a reader that reads library from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads library from file and returns it as a Library object;
    //          throws IOException if an error occurs reading data from file
    public Library read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseLibrary(jsonObject);
    }

    // EFFECTS: reads source file as a string and returns it;
    //          throws IOException if the file cannot be read
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(contentBuilder::append);
        }
        return contentBuilder.toString();
    }

    // REQUIRES: jsonObject contains a valid JSON representation of a library
    // EFFECTS: parses Library from JSON object and returns it
    private Library parseLibrary(JSONObject jsonObject) {
        Library library = new Library();
        addBooks(library, jsonObject);
        return library;
    }

    // REQUIRES: jsonObject contains a valid JSON array of books
    // MODIFIES: library
    // EFFECTS: parses books from JSON object and adds them to the library
    private void addBooks(Library library, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("books");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            library.addBook(parseBook(nextBook));
        }
    }


    // REQUIRES: jsonObject contains a valid JSON representation of a book
    // EFFECTS: parses a Book from JSON object and returns it
    private Book parseBook(JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        String author = jsonObject.getString("author");
        int pages = jsonObject.getInt("pages");
        boolean isRead = jsonObject.getBoolean("isRead");
    
        Book book = new Book(title, author, pages);
        book.setIsRead(isRead); // Use setter method to set isRead
        addReadingSessions(book, jsonObject);
        return book;
    }

   
    // REQUIRES: jsonObject contains a valid JSON array of reading sessions
    // MODIFIES: book
    // EFFECTS: parses reading sessions from JSON object and adds them to the book
    private void addReadingSessions(Book book, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("readingSessions");
        for (Object json : jsonArray) {
            JSONObject nextSession = (JSONObject) json;
            int minutesRead = nextSession.getInt("minutesRead");
            int lastPageRead = nextSession.getInt("lastPageRead");
            book.addReadingSession(minutesRead, lastPageRead);
        }
    }
}
