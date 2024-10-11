package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LibraryTest {
    Book testBook1;
    Book testBook2;
    Book testBook3;
    Library testLibrary;
    
    @BeforeEach
    void runBefore() {
        testBook1 = new Book("testBook1", "A", 10);
        testBook2 = new Book("testBook2", "B", 15);
        testBook3 = new Book("testBook3", "C", 20);
        testLibrary = new Library();

    }

    @Test
    void testConstructor() {
        assertTrue(testLibrary.getListBooks().isEmpty());
    }

    @Test
    void testAddSingleBook() {
        testLibrary.addBook(testBook1);
        assertEquals(1, testLibrary.getListBooks().size());
        assertTrue(testLibrary.getListBooks().contains(testBook1));
    }

    @Test
    void testAddMultipleBook() {
        testLibrary.addBook(testBook1);
        testLibrary.addBook(testBook2);
        assertEquals(2, testLibrary.getListBooks().size());
        assertTrue(testLibrary.getListBooks().contains(testBook1));
        assertTrue(testLibrary.getListBooks().contains(testBook2));

    }

    @Test
    void testRemoveSingleBook() {
        testLibrary.addBook(testBook1);
        testLibrary.removeBook("testBook1");
        assertEquals(0, testLibrary.getListBooks().size());
        assertFalse(testLibrary.getListBooks().contains(testBook1));
    }

    @Test 
    void testRemoveSingleBookInMultipleBooks() {
        testLibrary.addBook(testBook1);
        testLibrary.addBook(testBook2);
        testLibrary.addBook(testBook3);
        assertEquals(3, testLibrary.getListBooks().size());

        testLibrary.removeBook("testBook2");
        assertEquals(2, testLibrary.getListBooks().size());
        assertFalse(testLibrary.getListBooks().contains(testBook2));

    }

    @Test 
    void testRemoveMultipleBooks() {
        testLibrary.addBook(testBook1);
        testLibrary.addBook(testBook2);
        testLibrary.addBook(testBook3);
        assertEquals(3, testLibrary.getListBooks().size());

        testLibrary.removeBook("testBook2");
        assertEquals(2, testLibrary.getListBooks().size());
        assertFalse(testLibrary.getListBooks().contains(testBook2));

        testLibrary.removeBook("testBook1");
        assertEquals(1, testLibrary.getListBooks().size());
        assertFalse(testLibrary.getListBooks().contains(testBook1));

        assertTrue(testLibrary.getListBooks().contains(testBook3));

    }

    @Test
    void testRemoveNonExistBook() {
        testLibrary.addBook(testBook1);
        assertEquals(1, testLibrary.getListBooks().size());

        testLibrary.removeBook("Non Exist Book");
        assertEquals(1, testLibrary.getListBooks().size());
        assertTrue(testLibrary.getListBooks().contains(testBook1));

    }

    @Test
    void testGetBookByTitle() {
        testLibrary.addBook(testBook1);
        Book foundBook = testLibrary.getBookByTitle("testBook1");
        assertNotNull(foundBook);
        assertEquals("testBook1", foundBook.getTitle());
    }

    @Test 
    void testGetAllBookTitles() {
        testLibrary.addBook(testBook1);
        testLibrary.addBook(testBook2);
        testLibrary.addBook(testBook3);

        List<String> bookTitles = testLibrary.getAllBookTitles();
        assertEquals(3, bookTitles.size());
        assertEquals("testBook1", bookTitles.get(0));

    }

    @Test 
    void testGetBookByTitleNonExistent() {
        testLibrary.addBook(testBook1);
        assertNull(testLibrary.getBookByTitle("Nonexistent Book"));
    }

    @Test
    void testGetReadBooks() {
    // Initially, there should be no read books
        assertTrue(testLibrary.getReadBooks().isEmpty());

    // Add books, mark one as read, and verify
        testLibrary.addBook(testBook1);
        testLibrary.addBook(testBook2);
        testBook1.addReadingSession(10, 10); // Marks book1 as read

        List<String> readBooks = testLibrary.getReadBooks();
        assertEquals(1, readBooks.size());
        assertTrue(readBooks.contains("testBook1"));
        assertFalse(readBooks.contains("testBook2"));

    // Mark the second book as read and verify again
        testBook2.addReadingSession(15, 15); // Marks book2 as read
        readBooks = testLibrary.getReadBooks();
        assertEquals(2, readBooks.size());
        assertTrue(readBooks.contains("testBook1"));
        assertTrue(readBooks.contains("testBook2"));
    }


}
