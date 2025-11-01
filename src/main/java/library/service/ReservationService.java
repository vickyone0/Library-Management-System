package library.service;

import library.exception.BookNotFoundException;
import library.exception.PatronNotFoundException;
import library.model.Book;
import library.model.Reservation;
import library.pattern.observer.BookAvailabilityObserver;
import library.pattern.observer.Observer;
import library.pattern.observer.Subject;
import library.repository.BookRepository;
import library.repository.PatronRepository;
import library.repository.ReservationRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service for managing book reservations with Observer pattern for notifications.
 * Demonstrates Observer design pattern and Single Responsibility Principle.
 */
public class ReservationService implements Subject {
    private static final Logger logger = Logger.getLogger(ReservationService.class.getName());
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final List<Observer> observers;
    
    public ReservationService(ReservationRepository reservationRepository,
                             BookRepository bookRepository,
                             PatronRepository patronRepository) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.observers = new ArrayList<>();
        
        // Register default observer
        registerObserver(new BookAvailabilityObserver());
    }
    
    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        logger.log(Level.INFO, "Observer registered: {0}", observer.getClass().getSimpleName());
    }
    
    @Override
    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
        logger.log(Level.INFO, "Observer unregistered: {0}", observer.getClass().getSimpleName());
    }
    
    @Override
    public void notifyObservers(Reservation reservation) {
        for (Observer observer : observers) {
            observer.update(reservation);
        }
    }
    
    public Reservation createReservation(String isbn, String patronId, String branchId) 
            throws BookNotFoundException, PatronNotFoundException {
        // Validate book exists
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book == null) {
            logger.log(Level.WARNING, "Reservation attempted for non-existent book: {0}", isbn);
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found");
        }
        
        // Validate patron exists
        if (!patronRepository.patronExists(patronId)) {
            logger.log(Level.WARNING, "Reservation attempted by non-existent patron: {0}", patronId);
            throw new PatronNotFoundException("Patron with ID " + patronId + " not found");
        }
        
        // Check if book is already available
        if (book.isAvailable()) {
            logger.log(Level.INFO, "Book {0} is available, no reservation needed", isbn);
            // Still create reservation but mark it as fulfilled immediately
        }
        
        String reservationId = "RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Reservation reservation = new Reservation(reservationId, isbn, patronId, branchId);
        reservationRepository.addReservation(reservation);
        
        logger.log(Level.INFO, "Reservation created: {0} for book {1} by patron {2}", 
            new Object[]{reservationId, isbn, patronId});
        
        // If book is available, notify immediately
        if (book.isAvailable()) {
            notifyObservers(reservation);
            reservation.setNotified(true);
            reservationRepository.updateReservation(reservation);
        }
        
        return reservation;
    }
    
    public void cancelReservation(String reservationId) {
        Reservation reservation = reservationRepository.getReservationById(reservationId);
        if (reservation != null) {
            reservation.setActive(false);
            reservationRepository.updateReservation(reservation);
            logger.log(Level.INFO, "Reservation cancelled: {0}", reservationId);
        }
    }
    
    public List<Reservation> getReservationsByPatron(String patronId) {
        return reservationRepository.getReservationsByPatron(patronId);
    }
    
    public List<Reservation> getReservationsByBook(String isbn) {
        return reservationRepository.getReservationsByBook(isbn);
    }
    
    /**
     * Called when a book is returned to check for waiting reservations.
     */
    public void checkAndNotifyReservations(String isbn) {
        Book book = bookRepository.getBookByIsbn(isbn);
        if (book != null && book.isAvailable()) {
            List<Reservation> activeReservations = 
                reservationRepository.getActiveReservationsByBook(isbn);
            
            // Notify the first active reservation (FIFO)
            for (Reservation reservation : activeReservations) {
                if (!reservation.isNotified()) {
                    notifyObservers(reservation);
                    reservation.setNotified(true);
                    reservationRepository.updateReservation(reservation);
                    logger.log(Level.INFO, "Notified reservation {0} for available book {1}", 
                        new Object[]{reservation.getReservationId(), isbn});
                    break; // Notify only the first waiting patron
                }
            }
        }
    }
}

