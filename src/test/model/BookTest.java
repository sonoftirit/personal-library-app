package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookTest {
    Book testBook;

    @BeforeEach
    void runBefore() {
        testBook = new Book("testBook","A", 10);
    }

    @Test
    void testConstructor() {
        assertEquals("testBook", testBook.getTitle());
        assertEquals("A", testBook.getAuthor());
        assertEquals(10, testBook.getTotalPages());
        assertFalse(testBook.isRead());
        assertTrue(testBook.getReadingSessions().isEmpty());
    }

    @Test
    void testAddSingleReadingSessionBookFinish() {
        assertFalse(testBook.isRead());
        testBook.addReadingSession(10, 10);
        assertEquals(1, testBook.getReadingSessions().size());
        assertTrue(testBook.isRead());
    }

    @Test
    void testAddSingleReadingSessionBookNotFinished() {
        testBook.addReadingSession(10, 5);
        assertEquals(1, testBook.getReadingSessions().size());
        assertFalse(testBook.isRead());

    } 

    @Test
    void testAddMultipleReadingSessionBookFinished() {
        testBook.addReadingSession(10, 5);
        assertEquals(1, testBook.getReadingSessions().size());
        assertFalse(testBook.isRead());

        testBook.addReadingSession(10, 10);
        assertEquals(2, testBook.getReadingSessions().size());
        assertTrue(testBook.isRead());
    } 

    @Test
    void testAddMultipleReadingSessionBookNotFinished() {
        testBook.addReadingSession(10, 5);
        assertEquals(1, testBook.getReadingSessions().size());
        assertFalse(testBook.isRead());

        testBook.addReadingSession(10, 7);
        assertEquals(2, testBook.getReadingSessions().size());
        assertFalse(testBook.isRead());
    } 

    @Test
    void testGetTotalMinutesReadSingleSession() {

        testBook.addReadingSession(5, 5);
        assertEquals(5, testBook.getTotalMinutesRead());
    }

    @Test
    void testGetTotalMinutesReadMultipleSession() {
        assertEquals(0, testBook.getTotalMinutesRead());

        testBook.addReadingSession(5, 5);
        testBook.addReadingSession(2, 7);
        assertEquals(7, testBook.getTotalMinutesRead());

    }

    @Test
    void testIsRead() {
        assertFalse(testBook.isRead());

        testBook.addReadingSession(10, 10);
        assertTrue(testBook.isRead());
    }

    @Test
    void testToString() {
        assertTrue(testBook.toString().contains("[ title = testBook, author = A, pages = 10, isRead = false ]"));
    }

    @Test
    void testToStringAfterBookIsRead() {
        testBook.addReadingSession(10, 10);
        assertTrue(testBook.toString().contains("[ title = testBook, author = A, pages = 10, isRead = true ]"));
    }

}
