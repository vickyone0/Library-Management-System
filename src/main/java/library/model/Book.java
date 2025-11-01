package library.model;

import java.util.Objects;

/**
 * Represents a book in the library system.
 * This class demonstrates encapsulation by keeping attributes private
 * and providing controlled access through getters and setters.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private String branchId;
    private boolean isAvailable;
    
    public Book(String isbn, String title, String author, int publicationYear, String branchId) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.branchId = branchId;
        this.isAvailable = true;
    }
    
    // Getters
    public String getIsbn() {
        return isbn;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getPublicationYear() {
        return publicationYear;
    }
    
    public String getBranchId() {
        return branchId;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    // Setters
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public void checkout() {
        this.isAvailable = false;
    }
    
    public void returnBook() {
        this.isAvailable = true;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publicationYear=" + publicationYear +
                ", branchId='" + branchId + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}

