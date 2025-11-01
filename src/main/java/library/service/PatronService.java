package library.service;

import library.exception.PatronNotFoundException;
import library.model.Patron;
import library.pattern.factory.LibraryFactory;
import library.repository.PatronRepository;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service for managing patrons.
 * Demonstrates Single Responsibility Principle.
 */
public class PatronService {
    private static final Logger logger = Logger.getLogger(PatronService.class.getName());
    private final PatronRepository patronRepository;
    
    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }
    
    public Patron addPatron(String patronId, String name, String email, String phoneNumber) {
        Patron patron = LibraryFactory.createPatron(patronId, name, email, phoneNumber);
        patronRepository.addPatron(patron);
        logger.log(Level.INFO, "Patron added: {0}", patron.getPatronId());
        return patron;
    }
    
    public void removePatron(String patronId) throws PatronNotFoundException {
        if (!patronRepository.patronExists(patronId)) {
            logger.log(Level.WARNING, "Attempt to remove non-existent patron: {0}", patronId);
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        patronRepository.removePatron(patronId);
        logger.log(Level.INFO, "Patron removed: {0}", patronId);
    }
    
    public Patron updatePatron(String patronId, String name, String email, String phoneNumber) 
            throws PatronNotFoundException {
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            logger.log(Level.WARNING, "Attempt to update non-existent patron: {0}", patronId);
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        
        if (name != null) patron.setName(name);
        if (email != null) patron.setEmail(email);
        if (phoneNumber != null) patron.setPhoneNumber(phoneNumber);
        
        patronRepository.updatePatron(patron);
        logger.log(Level.INFO, "Patron updated: {0}", patronId);
        return patron;
    }
    
    public Patron getPatronById(String patronId) throws PatronNotFoundException {
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        return patron;
    }
    
    public List<Patron> getAllPatrons() {
        return patronRepository.getAllPatrons();
    }
}

