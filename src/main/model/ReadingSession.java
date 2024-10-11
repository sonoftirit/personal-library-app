package model;

//Represents a reading session for Book each reading session will have 
//number of minutes read and last page read.
public class ReadingSession {

    private int minutesRead;
    private int lastPageRead;


    //Constructor of ReadingSession
    //REQUIRES: minutesRead > 0 and lastPageRead > readingSession.getLastPageRead();
    //EFFECTS: constructs a new reading session with 
    public ReadingSession(int minutesRead, int lastPageRead) {
        this.minutesRead = minutesRead;
        this.lastPageRead = lastPageRead;
    }

    //EFFECTS: returns the number of minutes read 
    public int getMinutesRead() {
        return this.minutesRead;
    }

    //EFFECTS: return the last page read 
    public int getLastPageRead() {
        return this.lastPageRead;
    }

}
