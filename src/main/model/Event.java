package model;

import java.util.Calendar;
import java.util.Date;

/**
 * Represents a single event in the application.
 */
public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;

    /**
     * EFFECTS: Creates an event with the given description and the current date/time stamp.
     *
     * @param description A string describing the event.
     */
    public Event(String description) {
        dateLogged = Calendar.getInstance().getTime();
        this.description = description;
    }

    /**
     * EFFECTS: Returns the date of the event.
     */
    public Date getDate() {
        return dateLogged;
    }

    /**
     * EFFECTS: Returns the description of the event.
     */
    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Event otherEvent = (Event) other;
        return dateLogged.equals(otherEvent.dateLogged) && description.equals(otherEvent.description);
    }

    @Override
    public int hashCode() {
        return HASH_CONSTANT * dateLogged.hashCode() + description.hashCode();
    }

    @Override
    public String toString() {
        return dateLogged.toString() + "\n" + description;
    }
}
