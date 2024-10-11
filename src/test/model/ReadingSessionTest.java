package model;

import static org.junit.jupiter.api.Assertions.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReadingSessionTest {
    ReadingSession testReadingSession;

    @BeforeEach
    void runBefore() {
        testReadingSession = new ReadingSession(10, 5);
    }

    @Test
    void testConstructor() {
        assertEquals(10,testReadingSession.getMinutesRead());
        assertEquals(5, testReadingSession.getLastPageRead());
    }

}
