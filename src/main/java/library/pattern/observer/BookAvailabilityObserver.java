package library.pattern.observer;

import library.model.Reservation;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Concrete observer implementation that handles book availability notifications.
 * This demonstrates the Observer design pattern for the reservation system.
 */
public class BookAvailabilityObserver implements Observer {
    private static final Logger logger = Logger.getLogger(BookAvailabilityObserver.class.getName());
    
    @Override
    public void update(Reservation reservation) {
        logger.log(Level.INFO, 
            "Notification: Book {0} is now available for patron {1}", 
            new Object[]{reservation.getIsbn(), reservation.getPatronId()});
        
        // In a real system, this would send an email, SMS, or push notification
        System.out.println(String.format(
            "NOTIFICATION: Book '%s' is now available! Reservation ID: %s",
            reservation.getIsbn(), reservation.getReservationId()));
    }
}

