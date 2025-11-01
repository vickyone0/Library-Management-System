package library.pattern.factory;

import library.model.Book;
import library.model.Branch;
import library.model.Patron;

/**
 * Factory Pattern implementation for creating library entities.
 * This demonstrates the Factory design pattern and Single Responsibility Principle.
 */
public class LibraryFactory {
    private static int bookCounter = 1;
    private static int patronCounter = 1;
    private static int branchCounter = 1;
    
    /**
     * Creates a new Book instance with a generated ID if ISBN is not provided.
     */
    public static Book createBook(String isbn, String title, String author, 
                                  int publicationYear, String branchId) {
        if (isbn == null || isbn.isEmpty()) {
            isbn = "ISBN-" + String.format("%06d", bookCounter++);
        }
        return new Book(isbn, title, author, publicationYear, branchId);
    }
    
    /**
     * Creates a new Patron instance with a generated ID.
     */
    public static Patron createPatron(String patronId, String name, 
                                     String email, String phoneNumber) {
        if (patronId == null || patronId.isEmpty()) {
            patronId = "PATRON-" + String.format("%06d", patronCounter++);
        }
        return new Patron(patronId, name, email, phoneNumber);
    }
    
    /**
     * Creates a new Branch instance with a generated ID.
     */
    public static Branch createBranch(String branchId, String name, 
                                      String address, String phoneNumber) {
        if (branchId == null || branchId.isEmpty()) {
            branchId = "BRANCH-" + String.format("%06d", branchCounter++);
        }
        return new Branch(branchId, name, address, phoneNumber);
    }
}

