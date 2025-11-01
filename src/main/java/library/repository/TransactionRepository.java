package library.repository;

import library.model.Transaction;
import java.util.*;

/**
 * Repository for managing transaction records.
 */
public class TransactionRepository {
    private final Map<String, Transaction> transactions; // Transaction ID -> Transaction
    private final Map<String, List<Transaction>> transactionsByPatron; // Patron ID -> List of Transactions
    private final Map<String, List<Transaction>> transactionsByBook; // ISBN -> List of Transactions
    
    public TransactionRepository() {
        this.transactions = new HashMap<>();
        this.transactionsByPatron = new HashMap<>();
        this.transactionsByBook = new HashMap<>();
    }
    
    public void addTransaction(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
        transactionsByPatron.computeIfAbsent(transaction.getPatronId(), 
            k -> new ArrayList<>()).add(transaction);
        transactionsByBook.computeIfAbsent(transaction.getIsbn(), 
            k -> new ArrayList<>()).add(transaction);
    }
    
    public Transaction getTransactionById(String transactionId) {
        return transactions.get(transactionId);
    }
    
    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions.values());
    }
    
    public List<Transaction> getTransactionsByPatron(String patronId) {
        return transactionsByPatron.getOrDefault(patronId, new ArrayList<>());
    }
    
    public List<Transaction> getTransactionsByBook(String isbn) {
        return transactionsByBook.getOrDefault(isbn, new ArrayList<>());
    }
}

