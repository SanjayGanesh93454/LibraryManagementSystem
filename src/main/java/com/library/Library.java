package com.library;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class Library {

    private static final Logger logger =
            Logger.getLogger(Library.class.getName());

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        try {
            if (book == null || book.getTitle() == null ||
                    book.getTitle().isBlank()) {
                throw new IllegalArgumentException("Invalid book details");
            }

            for (Book b : books) {
                if (b.getId() == book.getId()) {
                    throw new IllegalArgumentException("Book ID already exists");
                }
            }

            books.add(book);
            System.out.println("Book added successfully!");

        } catch (IllegalArgumentException e) {
            logger.warning("Add book failed: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            System.out.println(
                    book.getId() + " | " +
                            book.getTitle() + " | " +
                            book.getAuthor() + " | " +
                            (book.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }

    public void borrowBook(int id) {
        try {
            Book book = findBook(id);

            if (!book.isAvailable()) {
                throw new IllegalStateException("Book already borrowed");
            }

            book.setAvailable(false);
            System.out.println("Book borrowed successfully!");

        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            logger.warning("Borrow operation failed: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void returnBook(int id) {
        try {
            Book book = findBook(id);

            if (book.isAvailable()) {
                throw new IllegalStateException("Book is not borrowed");
            }

            book.setAvailable(true);
            System.out.println("Book returned successfully!");

        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            logger.warning("Return operation failed: " + e.getMessage());
            System.out.println("Error: " + e.getMessage());
        }
    }

    private Book findBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        throw new IllegalArgumentException("Book not found");
    }
}