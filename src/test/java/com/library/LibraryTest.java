
package com.library;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    @Test
    void testAddBook() {
        Library library = new Library();

        assertDoesNotThrow(() ->
                library.addBook(
                        new Book(1, "Java", "James")
                ));
    }

    @Test
    void testInvalidBook() {
        Library library = new Library();

        assertDoesNotThrow(() ->
                library.addBook(null));
    }

    @Test
    void testBorrowAndReturnBook() {
        Library library = new Library();

        Book book = new Book(1, "Java", "James");

        library.addBook(book);
        library.borrowBook(1);

        assertFalse(book.isAvailable());

        library.returnBook(1);

        assertTrue(book.isAvailable());
    }
}
