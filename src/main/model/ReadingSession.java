package model;

import org.json.JSONObject;

import persistence.Writable;

//Represents a reading session for Book each reading session will have 
//number of minutes read and last page read.
public class ReadingSession implements Writable {

    private int minutesRead;
    private int lastPageRead;


    //Constructor of ReadingSession
    //REQUIRES: minutesRead > 0 and lastPageRead > readingSession.getLastPageRead();
    //EFFECTS: constructs a new reading session with 
    public ReadingSession(int minutesRead, int lastPageRead) {
        this.minutesRead = minutesRead;
        this.lastPageRead = lastPageRead;
    }

    // EFFECTS: returns this reading session as a JSON object
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("minutesRead", minutesRead);
        json.put("lastPageRead", lastPageRead);
        return json;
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
