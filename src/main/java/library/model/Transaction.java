package library.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a book transaction (checkout or return).
 * This class demonstrates encapsulation and immutability for transaction records.
 */
public class Transaction {
    private String transactionId;
    private String isbn;
    private String patronId;
    private String branchId;
    private TransactionType type;
    private LocalDateTime timestamp;
    
    public enum TransactionType {
        CHECKOUT, RETURN, RESERVATION
    }
    
    public Transaction(String transactionId, String isbn, String patronId, 
                       String branchId, TransactionType type) {
        this.transactionId = transactionId;
        this.isbn = isbn;
        this.patronId = patronId;
        this.branchId = branchId;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getPatronId() {
        return patronId;
    }
    
    public String getBranchId() {
        return branchId;
    }
    
    public TransactionType getType() {
        return type;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(transactionId, that.transactionId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(transactionId);
    }
    
    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", patronId='" + patronId + '\'' +
                ", branchId='" + branchId + '\'' +
                ", type=" + type +
                ", timestamp=" + timestamp +
                '}';
    }
}

