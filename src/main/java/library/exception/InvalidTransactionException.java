package library.exception;

/**
 * Exception thrown when a transaction operation is invalid.
 */
public class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String message) {
        super(message);
    }
}

