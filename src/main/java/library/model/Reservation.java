package library.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Represents a book reservation made by a patron.
 * Used in the reservation system for tracking book requests.
 */
public class Reservation {
    private String reservationId;
    private String isbn;
    private String patronId;
    private String branchId;
    private LocalDateTime reservationDate;
    private boolean isNotified;
    private boolean isActive;
    
    public Reservation(String reservationId, String isbn, String patronId, String branchId) {
        this.reservationId = reservationId;
        this.isbn = isbn;
        this.patronId = patronId;
        this.branchId = branchId;
        this.reservationDate = LocalDateTime.now();
        this.isNotified = false;
        this.isActive = true;
    }
    
    // Getters
    public String getReservationId() {
        return reservationId;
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
    
    public LocalDateTime getReservationDate() {
        return reservationDate;
    }
    
    public boolean isNotified() {
        return isNotified;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    // Setters
    public void setNotified(boolean notified) {
        isNotified = notified;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(reservationId, that.reservationId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(reservationId);
    }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", patronId='" + patronId + '\'' +
                ", branchId='" + branchId + '\'' +
                ", reservationDate=" + reservationDate +
                ", isNotified=" + isNotified +
                ", isActive=" + isActive +
                '}';
    }
}

