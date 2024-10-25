package PersistenceTest;

import model.Book;
import model.Library;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.JsonReader;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {
    private JsonReader reader;
    private Library library;

    @BeforeEach
    void runBefore() {
        library = new Library();
    }

    @Test
    void testReaderNonExistentFile() {
        reader = new JsonReader("./data/noSuchFile.json");
        try {
            library = reader.read();
            fail("Expected IOException");
        } catch (IOException e) {
            // Expected exception, test passed
        }
    }

    @Test
    void testReaderEmptyLibrary() {
        reader = new JsonReader("./data/testWriterEmptyLibrary.json"); // File created by JsonWriterTest
        try {
            library = reader.read();
            assertEquals(0, library.getAllBookTitles().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralLibrary() {
        reader = new JsonReader("./data/testWriterGeneralLibrary.json"); 
        try {
            library = reader.read();
            assertEquals(2, library.getAllBookTitles().size());

            Book book1 = library.getBookByTitle("The Great Gatsby");
            assertEquals("The Great Gatsby", book1.getTitle());
            assertEquals("F. Scott Fitzgerald", book1.getAuthor());
            assertEquals(180, book1.getTotalPages());
            assertTrue(book1.isRead());
            assertEquals(2, book1.getReadingSessions().size());

            Book book2 = library.getBookByTitle("Moby Dick");
            assertEquals("Moby Dick", book2.getTitle());
            assertEquals("Herman Melville", book2.getAuthor());
            assertEquals(600, book2.getTotalPages());
            assertFalse(book2.isRead());
            assertEquals(0, book2.getReadingSessions().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
