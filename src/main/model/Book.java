package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Book class represent a single book in personla Library.
// Each book will store information, such as title, author, number of pages, 
// whether the book has been read or not, and it also has
// list of reading sessions that tracks user progress through the book 
public class Book implements Writable {

    private String title;                         // Title of the book
    private String author;                        // Author of the book
    private int totalPages;                       // Number of total pages in the book
    private boolean isRead;                       // If the book is read or not read
    private List<ReadingSession> readingSessions;  // list of reading sessions 

    //Constructor of book class
    //REQUIRES: title and author are not null, non-empty Strings and 
    //          totalPages > 0 
    //EFFECTS: Initializes a new book with given title, author and total number
    //         of pages. Sets the reading status to false (not read)
    //         and initialzies empty list of reading sessions.
    public Book(String title, String author, int totalPages) {
        this.title = title;
        this.author = author;
        this.totalPages = totalPages;
        this.isRead = false;
        this.readingSessions = new ArrayList<>();
    }

    //EFFECTS: Returns the title of the book 
    public String getTitle() {
        return this.title;
    }

    //EFFECTS: returns the author of the book 
    public String getAuthor() {
        return this.author;
    }

    //EFFECTS: returns the total pages of the book 
    public int getTotalPages() {
        return this.totalPages;
    }

    //EFFECTS: returns the status of the book whether its finished or not
    public Boolean isRead() {
        return this.isRead;
    }

     
    //REQUIRES: minutesRead > 0, lastPageRead > 0, lastPageRead <= totalPages,
    //          lastPageRead >= the current last page read in previous sessions
    //MODIFIES: this
    //EFFECTS: Adds a new reading session with the given minutesRead and lastPageRead.
    //        If the last page read equals the total number of pages, the book is marked as read.
    public void addReadingSession(int minutesRead, int lastPageRead) {
        readingSessions.add(new ReadingSession(minutesRead, lastPageRead));
        if (lastPageRead == totalPages) {
            isRead = true;
        }
    }

    //EFFECTS: Returns the list of reading sessions 
    public List<ReadingSession> getReadingSessions() {
        return readingSessions;
    }

    //EFFECTS; return the total number of minutes read for this book summing up
    //         all the minutes read in the reading session
    public int getTotalMinutesRead() {
        int totalMinutes = 0;
        for (ReadingSession session: readingSessions) {
            totalMinutes += session.getMinutesRead();
        }

        return totalMinutes;
    }

    //EFFECTS: setts the book to read or not read
    public void setIsRead(boolean isRead) {
        this.isRead = isRead;
    }

    // EFFECTS: returns this book as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("title", title);
        json.put("author", author);
        json.put("pages", totalPages);
        json.put("isRead", isRead);
        json.put("readingSessions", sessionsToJson());
        return json;
    }

      // EFFECTS: returns reading sessions as a JSON array
    private JSONArray sessionsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (ReadingSession session : readingSessions) {
            jsonArray.put(session.toJson());
        }
        return jsonArray;
    }


    //EFFECTS: Returns a string representation of the book, including its title, author, 
    //          total number of pages, and whether the book has been read.
    @Override
    public String toString() {
        return "[ title = " + title + ", author = " + author + ", pages = " + totalPages 
                +  ", isRead = " + isRead + " ]";
    }



}
