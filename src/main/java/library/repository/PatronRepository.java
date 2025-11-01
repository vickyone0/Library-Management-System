package library.repository;

import library.model.Patron;
import java.util.*;

/**
 * Repository for managing patrons in the library system.
 * Demonstrates encapsulation and use of Java Collections (Map).
 */
public class PatronRepository {
    private final Map<String, Patron> patrons; // Patron ID -> Patron
    
    public PatronRepository() {
        this.patrons = new HashMap<>();
    }
    
    public void addPatron(Patron patron) {
        patrons.put(patron.getPatronId(), patron);
    }
    
    public void removePatron(String patronId) {
        patrons.remove(patronId);
    }
    
    public Patron getPatronById(String patronId) {
        return patrons.get(patronId);
    }
    
    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patrons.values());
    }
    
    public boolean patronExists(String patronId) {
        return patrons.containsKey(patronId);
    }
    
    public void updatePatron(Patron patron) {
        if (patrons.containsKey(patron.getPatronId())) {
            patrons.put(patron.getPatronId(), patron);
        }
    }
}

