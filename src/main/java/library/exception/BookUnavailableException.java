package library.exception;

/**
 * Exception thrown when a book is not available for checkout.
 */
public class BookUnavailableException extends Exception {
    public BookUnavailableException(String message) {
        super(message);
    }
}

