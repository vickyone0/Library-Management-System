package library.pattern.observer;

/**
 * Subject interface for the Observer design pattern.
 * Allows observers to register and unregister for notifications.
 */
public interface Subject {
    /**
     * Register an observer to receive notifications.
     * @param observer The observer to register
     */
    void registerObserver(Observer observer);
    
    /**
     * Unregister an observer from receiving notifications.
     * @param observer The observer to unregister
     */
    void unregisterObserver(Observer observer);
    
    /**
     * Notify all registered observers about a change.
     * @param reservation The reservation that triggered the notification
     */
    void notifyObservers(library.model.Reservation reservation);
}

