package library;

import library.exception.*;
import library.model.*;
import library.pattern.factory.LibraryFactory;
import library.repository.*;
import library.service.*;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main class demonstrating the Library Management System.
 * This class showcases all features including:
 * - Book and Patron management
 * - Lending operations
 * - Multi-branch support
 * - Reservation system
 * - Recommendation system
 */
public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    
    public static void main(String[] args) {
        // Setup logging
        setupLogging();
        
        logger.info("=== Library Management System Demo ===");
        
        // Initialize repositories
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();
        BranchRepository branchRepository = new BranchRepository();
        TransactionRepository transactionRepository = new TransactionRepository();
        ReservationRepository reservationRepository = new ReservationRepository();
        
        // Initialize services
        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        BranchService branchService = new BranchService(branchRepository, bookRepository);
        LendingService lendingService = new LendingService(
            bookRepository, patronRepository, transactionRepository);
        ReservationService reservationService = new ReservationService(
            reservationRepository, bookRepository, patronRepository);
        RecommendationService recommendationService = new RecommendationService(
            bookRepository, patronRepository);
        
        try {
            // === 1. Create Library Branches ===
            System.out.println("\n=== 1. Creating Library Branches ===");
            Branch branch1 = branchService.addBranch("BR001", 
                "Central Library", "123 Main St", "555-0101");
            Branch branch2 = branchService.addBranch("BR002", 
                "North Branch", "456 North Ave", "555-0102");
            
            System.out.println("Created branches:");
            System.out.println("- " + branch1);
            System.out.println("- " + branch2);
            
            // === 2. Add Books ===
            System.out.println("\n=== 2. Adding Books ===");
            Book book1 = bookService.addBook("978-0134685991", 
                "Effective Java", "Joshua Bloch", 2018, branch1.getBranchId());
            Book book2 = bookService.addBook("978-0596009205", 
                "Head First Design Patterns", "Eric Freeman", 2020, branch1.getBranchId());
            Book book3 = bookService.addBook("978-0134685991", 
                "Effective Java", "Joshua Bloch", 2018, branch2.getBranchId()); // Same book at different branch
            Book book4 = bookService.addBook("978-0134685991", 
                "Clean Code", "Robert C. Martin", 2008, branch1.getBranchId());
            
            System.out.println("Added books:");
            System.out.println("- " + book1.getTitle() + " by " + book1.getAuthor());
            System.out.println("- " + book2.getTitle() + " by " + book2.getAuthor());
            System.out.println("- " + book3.getTitle() + " by " + book3.getAuthor() + " (at " + branch2.getName() + ")");
            System.out.println("- " + book4.getTitle() + " by " + book4.getAuthor());
            
            // === 3. Add Patrons ===
            System.out.println("\n=== 3. Adding Patrons ===");
            Patron patron1 = patronService.addPatron("P001", 
                "John Doe", "john.doe@email.com", "555-1001");
            Patron patron2 = patronService.addPatron("P002", 
                "Jane Smith", "jane.smith@email.com", "555-1002");
            
            System.out.println("Added patrons:");
            System.out.println("- " + patron1.getName());
            System.out.println("- " + patron2.getName());
            
            // === 4. Search Functionality ===
            System.out.println("\n=== 4. Search Functionality ===");
            List<Book> searchResults = bookService.searchByAuthor("Joshua Bloch");
            System.out.println("Search by author 'Joshua Bloch': " + searchResults.size() + " results");
            searchResults.forEach(book -> 
                System.out.println("  - " + book.getTitle() + " (ISBN: " + book.getIsbn() + ")"));
            
            searchResults = bookService.searchByTitle("Effective");
            System.out.println("\nSearch by title 'Effective': " + searchResults.size() + " results");
            searchResults.forEach(book -> 
                System.out.println("  - " + book.getTitle() + " (ISBN: " + book.getIsbn() + ")"));
            
            // === 5. Book Checkout ===
            System.out.println("\n=== 5. Book Checkout ===");
            Transaction txn1 = lendingService.checkoutBook(
                book1.getIsbn(), patron1.getPatronId(), branch1.getBranchId());
            System.out.println("Transaction: " + txn1.getType() + " - " + 
                book1.getTitle() + " by " + patron1.getName());
            
            Transaction txn2 = lendingService.checkoutBook(
                book2.getIsbn(), patron1.getPatronId(), branch1.getBranchId());
            System.out.println("Transaction: " + txn2.getType() + " - " + 
                book2.getTitle() + " by " + patron1.getName());
            
            // === 6. Check Inventory ===
            System.out.println("\n=== 6. Inventory Status ===");
            System.out.println("Available books: " + bookService.getAvailableBooks().size());
            System.out.println("Borrowed books: " + bookService.getBorrowedBooks().size());
            
            // === 7. Reservation System ===
            System.out.println("\n=== 7. Reservation System ===");
            System.out.println("Patron " + patron2.getName() + " tries to reserve " + book1.getTitle());
            Reservation reservation = reservationService.createReservation(
                book1.getIsbn(), patron2.getPatronId(), branch1.getBranchId());
            System.out.println("Reservation created: " + reservation.getReservationId());
            
            // === 8. Book Return with Notification ===
            System.out.println("\n=== 8. Book Return (triggers notification) ===");
            Transaction txn3 = lendingService.returnBook(
                book1.getIsbn(), patron1.getPatronId(), branch1.getBranchId());
            System.out.println("Transaction: " + txn3.getType() + " - " + 
                book1.getTitle() + " returned by " + patron1.getName());
            
            // Check for reservations and notify
            reservationService.checkAndNotifyReservations(book1.getIsbn());
            
            // === 9. Multi-branch Book Transfer ===
            System.out.println("\n=== 9. Multi-branch Book Transfer ===");
            System.out.println("Transferring " + book4.getTitle() + 
                " from " + branch1.getName() + " to " + branch2.getName());
            branchService.transferBook(book4.getIsbn(), 
                branch1.getBranchId(), branch2.getBranchId());
            Book updatedBook = bookRepository.getBookByIsbn(book4.getIsbn());
            System.out.println("Book now at: " + 
                branchRepository.getBranchById(updatedBook.getBranchId()).getName());
            
            // === 10. Recommendation System ===
            System.out.println("\n=== 10. Recommendation System ===");
            List<Book> recommendations = recommendationService.getRecommendations(
                patron1.getPatronId(), 5);
            System.out.println("Recommendations for " + patron1.getName() + ":");
            if (recommendations.isEmpty()) {
                System.out.println("  No recommendations available yet");
            } else {
                recommendations.forEach(book -> 
                    System.out.println("  - " + book.getTitle() + " by " + book.getAuthor()));
            }
            
            // === 11. Patron Borrowing History ===
            System.out.println("\n=== 11. Patron Borrowing History ===");
            Patron updatedPatron = patronRepository.getPatronById(patron1.getPatronId());
            System.out.println("Borrowing history for " + updatedPatron.getName() + ":");
            System.out.println("  Total books borrowed: " + updatedPatron.getBorrowingHistory().size());
            System.out.println("  Currently borrowed: " + updatedPatron.getCurrentBorrowings().size());
            updatedPatron.getBorrowingHistory().forEach(isbn -> {
                Book book = bookRepository.getBookByIsbn(isbn);
                if (book != null) {
                    System.out.println("    - " + book.getTitle());
                }
            });
            
            // === 12. Update Operations ===
            System.out.println("\n=== 12. Update Operations ===");
            bookService.updateBook(book1.getIsbn(), "Effective Java (3rd Edition)", 
                null, null, null);
            System.out.println("Updated book title: " + bookRepository.getBookByIsbn(book1.getIsbn()).getTitle());
            
            patronService.updatePatron(patron1.getPatronId(), "John A. Doe", null, null);
            System.out.println("Updated patron name: " + 
                patronRepository.getPatronById(patron1.getPatronId()).getName());
            
            System.out.println("\n=== Demo Completed Successfully ===");
            
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error in demo execution", e);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void setupLogging() {
        // Configure logging to show INFO level and above
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(Level.INFO);
        
        // Remove default console handlers if needed
        java.util.logging.Handler[] handlers = rootLogger.getHandlers();
        for (java.util.logging.Handler handler : handlers) {
            handler.setLevel(Level.INFO);
        }
    }
}

