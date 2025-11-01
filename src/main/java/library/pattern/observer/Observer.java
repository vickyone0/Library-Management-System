package library.pattern.observer;

import library.model.Reservation;

/**
 * Observer interface for the Observer design pattern.
 * Used to notify observers about book availability changes.
 */
public interface Observer {
    /**
     * Called when a reserved book becomes available.
     * @param reservation The reservation that can now be fulfilled
     */
    void update(Reservation reservation);
}

