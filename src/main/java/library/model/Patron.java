package library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a library patron (member).
 * This class demonstrates encapsulation and aggregation
 * by maintaining a borrowing history list.
 */
public class Patron {
    private String patronId;
    private String name;
    private String email;
    private String phoneNumber;
    private List<String> borrowingHistory; // List of book ISBNs
    private List<String> currentBorrowings; // Currently borrowed books
    
    public Patron(String patronId, String name, String email, String phoneNumber) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowingHistory = new ArrayList<>();
        this.currentBorrowings = new ArrayList<>();
    }
    
    // Getters
    public String getPatronId() {
        return patronId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public List<String> getBorrowingHistory() {
        return new ArrayList<>(borrowingHistory); // Return copy for encapsulation
    }
    
    public List<String> getCurrentBorrowings() {
        return new ArrayList<>(currentBorrowings); // Return copy for encapsulation
    }
    
    // Setters
    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public void borrowBook(String isbn) {
        if (!currentBorrowings.contains(isbn)) {
            currentBorrowings.add(isbn);
        }
        if (!borrowingHistory.contains(isbn)) {
            borrowingHistory.add(isbn);
        }
    }
    
    public void returnBook(String isbn) {
        currentBorrowings.remove(isbn);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return Objects.equals(patronId, patron.patronId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(patronId);
    }
    
    @Override
    public String toString() {
        return "Patron{" +
                "patronId='" + patronId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", totalBorrowed=" + borrowingHistory.size() +
                ", currentlyBorrowed=" + currentBorrowings.size() +
                '}';
    }
}

