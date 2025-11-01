package library.service;

import library.exception.BookNotFoundException;
import library.exception.BookUnavailableException;
import library.exception.InvalidTransactionException;
import library.exception.PatronNotFoundException;
import library.model.Book;
import library.model.Patron;
import library.model.Transaction;
import library.repository.BookRepository;
import library.repository.PatronRepository;
import library.repository.TransactionRepository;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service for managing book lending operations (checkout and return).
 * Demonstrates Single Responsibility Principle.
 */
public class LendingService {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final TransactionRepository transactionRepository;
    
    public LendingService(BookRepository bookRepository, 
                         PatronRepository patronRepository,
                         TransactionRepository transactionRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.transactionRepository = transactionRepository;
    }
    
    public Transaction checkoutBook(String isbn, String patronId, String branchId) 
            throws BookNotFoundException, BookUnavailableException, PatronNotFoundException {
        // Validate book exists
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            logger.log(Level.WARNING, "Checkout attempted for non-existent book: {0}", isbn);
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        
        // Validate patron exists
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            logger.log(Level.WARNING, "Checkout attempted by non-existent patron: {0}", patronId);
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        
        // Check if book is available
        if (!book.isAvailable()) {
            logger.log(Level.WARNING, "Checkout attempted for unavailable book: {0}", isbn);
            throw new BookUnavailableException("Book with ISBN " + isbn + " is not available");
        }
        
        // Perform checkout
        book.checkout();
        patron.borrowBook(isbn);
        
        // Create transaction record
        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Transaction transaction = new Transaction(transactionId, isbn, patronId, branchId, 
            Transaction.TransactionType.CHECKOUT);
        transactionRepository.addTransaction(transaction);
        
        logger.log(Level.INFO, "Book {0} checked out to patron {1}", 
            new Object[]{isbn, patronId});
        
        return transaction;
    }
    
    public Transaction returnBook(String isbn, String patronId, String branchId) 
            throws BookNotFoundException, PatronNotFoundException, InvalidTransactionException {
        // Validate book exists
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            logger.log(Level.WARNING, "Return attempted for non-existent book: {0}", isbn);
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        
        // Validate patron exists
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            logger.log(Level.WARNING, "Return attempted by non-existent patron: {0}", patronId);
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        
        // Check if patron actually has this book
        if (!patron.getCurrentBorrowings().contains(isbn)) {
            logger.log(Level.WARNING, "Return attempted for book not borrowed by patron: {0} by {1}", 
                new Object[]{isbn, patronId});
            throw new InvalidTransactionException("Patron " + patronId + 
                " does not have book " + isbn + " checked out");
        }
        
        // Perform return
        book.returnBook();
        patron.returnBook(isbn);
        
        // Create transaction record
        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Transaction transaction = new Transaction(transactionId, isbn, patronId, branchId, 
            Transaction.TransactionType.RETURN);
        transactionRepository.addTransaction(transaction);
        
        logger.log(Level.INFO, "Book {0} returned by patron {1}", 
            new Object[]{isbn, patronId});
        
        return transaction;
    }
}

