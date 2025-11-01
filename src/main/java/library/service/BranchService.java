package library.service;

import library.model.Branch;
import library.pattern.factory.LibraryFactory;
import library.repository.BookRepository;
import library.repository.BranchRepository;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service for managing library branches and book transfers.
 */
public class BranchService {
    private static final Logger logger = Logger.getLogger(BranchService.class.getName());
    private final BranchRepository branchRepository;
    private final BookRepository bookRepository;
    
    public BranchService(BranchRepository branchRepository, BookRepository bookRepository) {
        this.branchRepository = branchRepository;
        this.bookRepository = bookRepository;
    }
    
    public Branch addBranch(String branchId, String name, String address, String phoneNumber) {
        Branch branch = LibraryFactory.createBranch(branchId, name, address, phoneNumber);
        branchRepository.addBranch(branch);
        logger.log(Level.INFO, "Branch added: {0}", branch.getBranchId());
        return branch;
    }
    
    public Branch getBranchById(String branchId) {
        return branchRepository.getBranchById(branchId);
    }
    
    public List<Branch> getAllBranches() {
        return branchRepository.getAllBranches();
    }
    
    public void transferBook(String isbn, String fromBranchId, String toBranchId) {
        var book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            logger.log(Level.WARNING, "Transfer attempted for non-existent book: {0}", isbn);
            return;
        }
        
        if (!book.getBranchId().equals(fromBranchId)) {
            logger.log(Level.WARNING, "Book {0} is not at branch {1}", 
                new Object[]{isbn, fromBranchId});
            return;
        }
        
        book.setBranchId(toBranchId);
        bookRepository.updateBook(book);
        logger.log(Level.INFO, "Book {0} transferred from {1} to {2}", 
            new Object[]{isbn, fromBranchId, toBranchId});
    }
}

