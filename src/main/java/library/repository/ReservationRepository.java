package library.repository;

import library.model.Reservation;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Repository for managing book reservations.
 */
public class ReservationRepository {
    private final Map<String, Reservation> reservations; // Reservation ID -> Reservation
    private final Map<String, List<Reservation>> reservationsByBook; // ISBN -> List of Reservations
    private final Map<String, List<Reservation>> reservationsByPatron; // Patron ID -> List of Reservations
    
    public ReservationRepository() {
        this.reservations = new HashMap<>();
        this.reservationsByBook = new HashMap<>();
        this.reservationsByPatron = new HashMap<>();
    }
    
    public void addReservation(Reservation reservation) {
        reservations.put(reservation.getReservationId(), reservation);
        reservationsByBook.computeIfAbsent(reservation.getIsbn(), 
            k -> new ArrayList<>()).add(reservation);
        reservationsByPatron.computeIfAbsent(reservation.getPatronId(), 
            k -> new ArrayList<>()).add(reservation);
    }
    
    public void removeReservation(String reservationId) {
        Reservation reservation = reservations.remove(reservationId);
        if (reservation != null) {
            List<Reservation> bookReservations = reservationsByBook.get(reservation.getIsbn());
            if (bookReservations != null) {
                bookReservations.remove(reservation);
            }
            List<Reservation> patronReservations = reservationsByPatron.get(reservation.getPatronId());
            if (patronReservations != null) {
                patronReservations.remove(reservation);
            }
        }
    }
    
    public Reservation getReservationById(String reservationId) {
        return reservations.get(reservationId);
    }
    
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations.values());
    }
    
    public List<Reservation> getReservationsByBook(String isbn) {
        return reservationsByBook.getOrDefault(isbn, new ArrayList<>());
    }
    
    public List<Reservation> getActiveReservationsByBook(String isbn) {
        return getReservationsByBook(isbn).stream()
                .filter(Reservation::isActive)
                .collect(Collectors.toList());
    }
    
    public List<Reservation> getReservationsByPatron(String patronId) {
        return reservationsByPatron.getOrDefault(patronId, new ArrayList<>());
    }
    
    public void updateReservation(Reservation reservation) {
        if (reservations.containsKey(reservation.getReservationId())) {
            reservations.put(reservation.getReservationId(), reservation);
        }
    }
}

