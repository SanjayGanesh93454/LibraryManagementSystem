package com.library;

import java.util.Scanner;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    private static final Logger logger =
            Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        try {
            Files.createDirectories(Path.of("logs"));

            FileHandler fileHandler =
                    new FileHandler("logs/library.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);

        } catch (IOException e) {
            System.err.println("Unable to initialize file logging.");
            logger.warning("Logging setup failed: " + e.getMessage());
        }

        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            try {
                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. Display Books");
                System.out.println("3. Borrow Book");
                System.out.println("4. Return Book");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                if (!scanner.hasNextInt()) {
                    scanner.nextLine();
                    throw new IllegalArgumentException("Enter a valid number");
                }

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = scanner.nextLine();

                        if (id <= 0 || title.isBlank() || author.isBlank()) {
                            throw new IllegalArgumentException(
                                    "Invalid book details");
                        }

                        library.addBook(new Book(id, title, author));
                        break;

                    case 2:
                        library.displayBooks();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        library.borrowBook(scanner.nextInt());
                        scanner.nextLine();
                        break;

                    case 4:
                        System.out.print("Enter Book ID: ");
                        library.returnBook(scanner.nextInt());
                        scanner.nextLine();
                        break;

                    case 5:
                        System.out.println("Thank you!");
                        scanner.close();
                        return;

                    default:
                        throw new IllegalArgumentException(
                                "Invalid menu choice");
                }

            } catch (IllegalArgumentException e) {
                logger.warning("Input error: " + e.getMessage());
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                logger.severe("Unexpected error: " + e.getMessage());
                System.out.println("Something went wrong. Try again.");
                scanner.nextLine();
            }
        }
    }
}