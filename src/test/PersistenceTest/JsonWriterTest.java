package PersistenceTest;

import model.Book;
import model.Library;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {
    private Library library;
    private JsonWriter writer;
    private JsonReader reader;

    @BeforeEach
    void runBefore() {
        library = new Library();
        writer = new JsonWriter("./data/testWriterGeneralLibrary.json");
        reader = new JsonReader("./data/testWriterGeneralLibrary.json");
    }

    @Test
    void testWriterInvalidFile() {
        try {
            writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("Expected FileNotFoundException");
        } catch (FileNotFoundException e) {
            // Expected exception, test passed
        }
    }

    @Test
    void testWriterEmptyLibrary() {
        try {
            writer = new JsonWriter("./data/testWriterEmptyLibrary.json");
            writer.open();
            writer.write(library);
            writer.close();

            reader = new JsonReader("./data/testWriterEmptyLibrary.json");
            library = reader.read();
            assertEquals(0, library.getAllBookTitles().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralLibrary() {
        try {
            Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 180);
            book1.addReadingSession(60, 90);
            book1.addReadingSession(60, 180); // Marks the book as read
            library.addBook(book1);

            Book book2 = new Book("Moby Dick", "Herman Melville", 600);
            library.addBook(book2);

            writer.open();
            writer.write(library);
            writer.close();

            library = reader.read();
            assertEquals(2, library.getAllBookTitles().size());

            Book loadedBook1 = library.getBookByTitle("The Great Gatsby");
            assertTrue(loadedBook1.isRead());
            assertEquals(2, loadedBook1.getReadingSessions().size());

            Book loadedBook2 = library.getBookByTitle("Moby Dick");
            assertFalse(loadedBook2.isRead());
            assertEquals(0, loadedBook2.getReadingSessions().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}

