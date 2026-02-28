import java.io.*;
import java.util.*;

class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}

class Book {
    private String isbn;
    private String title;
    private boolean isAvailable;

    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.isAvailable = true;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean status) { isAvailable = status; }
}

class Library {
    private List<Book> books;
    private final String DATA_FILE = "library_data.txt";

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void borrowBook(String isbn) throws LibraryException {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (!book.isAvailable()) {
                    throw new LibraryException("Book is already borrowed: " + book.getTitle());
                }
                book.setAvailable(false);
                System.out.println("Successfully borrowed: " + book.getTitle());
                return;
            }
        }
        throw new LibraryException("Book with ISBN " + isbn + " not found in system.");
    }

    public void saveLibraryData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (Book book : books) {
                writer.println(book.getIsbn() + "," + book.getTitle() + "," + book.isAvailable());
            }
            System.out.println("Data saved successfully to " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    public void loadLibraryData() {
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Book book = new Book(parts[0], parts[1]);
                    book.setAvailable(Boolean.parseBoolean(parts[2]));
                    books.add(book);
                }
            }
            System.out.println("Data loaded from storage.");
        } catch (FileNotFoundException e) {
            System.out.println("No existing data file found. Starting fresh.");
        } catch (IOException e) {
            System.err.println("Error loading data: " + e.getMessage());
        }
    }
}

public class Exercise16_Exceptions {
    public static void main(String[] args) {
        System.out.println("=== SUZA LIBRARY MANAGEMENT SYSTEM ===\n");

        Library suzaLib = new Library();
        
        suzaLib.addBook(new Book("978-01", "Introduction to OOP"));
        suzaLib.addBook(new Book("978-02", "Data Structures in Java"));
        suzaLib.addBook(new Book("978-03", "Zanzibar History"));

        try {
            System.out.println("Attempting to borrow ISBN: 978-02");
            suzaLib.borrowBook("978-02");
            
            System.out.println("\nAttempting to borrow the same book again...");
            suzaLib.borrowBook("978-02");
            
        } catch (LibraryException e) {
            System.out.println("CATCHED ERROR: " + e.getMessage());
        }

        try {
            System.out.println("\nSearching for non-existent ISBN...");
            suzaLib.borrowBook("000-00");
        } catch (LibraryException e) {
            System.out.println("CATCHED ERROR: " + e.getMessage());
        }

        System.out.println("\nSaving system state...");
        suzaLib.saveLibraryData();

        System.out.println("\n=== END OF EXERCISE 16 ===");
    }
}