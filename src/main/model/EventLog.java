package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton class representing a log of application events.
 */
public class EventLog implements Iterable<Event> {
    private static EventLog instance;
    private List<Event> events;

    /**
     * EFFECTS: Creates the event log and initializes the event list.
     */
    private EventLog() {
        events = new ArrayList<>();
    }

    /**
     * EFFECTS: Returns the singleton instance of the EventLog.
     */
    public static EventLog getInstance() {
        if (instance == null) {
            instance = new EventLog();
        }
        return instance;
    }

    /**
     * MODIFIES: this
     * EFFECTS: Adds an event to the log.
     */
    public void logEvent(Event e) {
        events.add(e);
    }

    /**
     * MODIFIES: this
     * EFFECTS: Clears all events from the log.
     */
    public void clear() {
        events.clear();
    }

    @Override
    public Iterator<Event> iterator() {
        return Collections.unmodifiableList(events).iterator();
    }
}
