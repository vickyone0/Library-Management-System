package library.pattern.strategy;

import library.model.Book;
import java.util.ArrayList;
import java.util.List;

/**
 * Concrete strategy for searching books by author.
 */
public class SearchByAuthorStrategy implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        List<Book> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();
        
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(lowerQuery)) {
                results.add(book);
            }
        }
        
        return results;
    }
}

