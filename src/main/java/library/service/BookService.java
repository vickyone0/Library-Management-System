package library.service;

import library.exception.BookNotFoundException;
import library.model.Book;
import library.pattern.factory.LibraryFactory;
import library.pattern.strategy.SearchStrategy;
import library.pattern.strategy.SearchByTitleStrategy;
import library.pattern.strategy.SearchByAuthorStrategy;
import library.pattern.strategy.SearchByISBNStrategy;
import library.repository.BookRepository;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service for managing books.
 * Demonstrates Single Responsibility Principle and Strategy Pattern for search.
 */
public class BookService {
    private static final Logger logger = Logger.getLogger(BookService.class.getName());
    private final BookRepository bookRepository;
    private SearchStrategy searchStrategy;
    
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        this.searchStrategy = new SearchByTitleStrategy(); // Default strategy
    }
    
    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
        logger.log(Level.INFO, "Search strategy changed to: {0}", strategy.getClass().getSimpleName());
    }
    
    public Book addBook(String isbn, String title, String author, 
                       int publicationYear, String branchId) {
        Book book = LibraryFactory.createBook(isbn, title, author, publicationYear, branchId);
        bookRepository.addBook(book);
        logger.log(Level.INFO, "Book added: {0}", book.getIsbn());
        return book;
    }
    
    public void removeBook(String isbn) throws BookNotFoundException {
        if (!bookRepository.bookExists(isbn)) {
            logger.log(Level.WARNING, "Attempt to remove non-existent book: {0}", isbn);
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        bookRepository.removeBook(isbn);
        logger.log(Level.INFO, "Book removed: {0}", isbn);
    }
    
    public Book updateBook(String isbn, String title, String author, 
                           Integer publicationYear, String branchId) 
            throws BookNotFoundException {
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            logger.log(Level.WARNING, "Attempt to update non-existent book: {0}", isbn);
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        
        if (title != null) book.setTitle(title);
        if (author != null) book.setAuthor(author);
        if (publicationYear != null) book.setPublicationYear(publicationYear);
        if (branchId != null) book.setBranchId(branchId);
        
        bookRepository.updateBook(book);
        logger.log(Level.INFO, "Book updated: {0}", isbn);
        return book;
    }
    
    public Book getBookByIsbn(String isbn) throws BookNotFoundException {
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        return book;
    }
    
    public List<Book> searchByTitle(String title) {
        setSearchStrategy(new SearchByTitleStrategy());
        List<Book> results = searchStrategy.search(bookRepository.getAllBooks(), title);
        logger.log(Level.INFO, "Search by title '{0}' returned {1} results", 
            new Object[]{title, results.size()});
        return results;
    }
    
    public List<Book> searchByAuthor(String author) {
        setSearchStrategy(new SearchByAuthorStrategy());
        List<Book> results = searchStrategy.search(bookRepository.getAllBooks(), author);
        logger.log(Level.INFO, "Search by author '{0}' returned {1} results", 
            new Object[]{author, results.size()});
        return results;
    }
    
    public List<Book> searchByISBN(String isbn) {
        setSearchStrategy(new SearchByISBNStrategy());
        List<Book> results = searchStrategy.search(bookRepository.getAllBooks(), isbn);
        logger.log(Level.INFO, "Search by ISBN '{0}' returned {1} results", 
            new Object[]{isbn, results.size()});
        return results;
    }
    
    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }
    
    public List<Book> getAvailableBooks() {
        return bookRepository.getAvailableBooks();
    }
    
    public List<Book> getBorrowedBooks() {
        return bookRepository.getBorrowedBooks();
    }
    
    public List<Book> getBooksByBranch(String branchId) {
        return bookRepository.getBooksByBranch(branchId);
    }
}

