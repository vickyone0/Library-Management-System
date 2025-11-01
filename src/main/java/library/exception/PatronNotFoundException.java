package library.exception;

/**
 * Exception thrown when a patron is not found in the system.
 */
public class PatronNotFoundException extends Exception {
    public PatronNotFoundException(String message) {
        super(message);
    }
}

