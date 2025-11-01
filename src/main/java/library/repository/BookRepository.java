package library.repository;

import library.model.Book;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Repository for managing books in the library system.
 * Demonstrates encapsulation and use of Java Collections (Map, List).
 */
public class BookRepository {
    private final Map<String, Book> books; // ISBN -> Book
    private final Map<String, List<Book>> booksByBranch; // Branch ID -> List of Books
    
    public BookRepository() {
        this.books = new HashMap<>();
        this.booksByBranch = new HashMap<>();
    }
    
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
        booksByBranch.computeIfAbsent(book.getBranchId(), k -> new ArrayList<>()).add(book);
    }
    
    public void removeBook(String isbn) {
        Book book = books.remove(isbn);
        if (book != null) {
            List<Book> branchBooks = booksByBranch.get(book.getBranchId());
            if (branchBooks != null) {
                branchBooks.remove(book);
            }
        }
    }
    
    public Book getBookByIsbn(String isbn) {
        return books.get(isbn);
    }
    
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }
    
    public List<Book> getBooksByBranch(String branchId) {
        return booksByBranch.getOrDefault(branchId, new ArrayList<>());
    }
    
    public List<Book> getAvailableBooks() {
        return books.values().stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
    
    public List<Book> getBorrowedBooks() {
        return books.values().stream()
                .filter(book -> !book.isAvailable())
                .collect(Collectors.toList());
    }
    
    public List<Book> getAvailableBooksByBranch(String branchId) {
        return getBooksByBranch(branchId).stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
    
    public boolean bookExists(String isbn) {
        return books.containsKey(isbn);
    }
    
    public void updateBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            Book oldBook = books.get(book.getIsbn());
            String oldBranchId = oldBook.getBranchId();
            String newBranchId = book.getBranchId();
            
            // Update the book
            books.put(book.getIsbn(), book);
            
            // Update branch mapping if branch changed
            if (!oldBranchId.equals(newBranchId)) {
                List<Book> oldBranchBooks = booksByBranch.get(oldBranchId);
                if (oldBranchBooks != null) {
                    oldBranchBooks.remove(oldBook);
                }
                booksByBranch.computeIfAbsent(newBranchId, k -> new ArrayList<>()).add(book);
            }
        }
    }
}

