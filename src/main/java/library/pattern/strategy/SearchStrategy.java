package library.pattern.strategy;

import library.model.Book;
import java.util.List;

/**
 * Strategy interface for different search algorithms.
 * This demonstrates the Strategy design pattern and Open/Closed Principle.
 */
public interface SearchStrategy {
    /**
     * Search for books based on the implemented strategy.
     * @param books The list of books to search through
     * @param query The search query
     * @return List of matching books
     */
    List<Book> search(List<Book> books, String query);
}

