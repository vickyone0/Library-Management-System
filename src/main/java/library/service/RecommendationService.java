package library.service;

import library.model.Book;
import library.model.Patron;
import library.repository.BookRepository;
import library.repository.PatronRepository;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Service for generating book recommendations based on patron borrowing history.
 * Demonstrates algorithm implementation and efficient data structure usage.
 */
public class RecommendationService {
    private static final Logger logger = Logger.getLogger(RecommendationService.class.getName());
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    
    public RecommendationService(BookRepository bookRepository, 
                                 PatronRepository patronRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }
    
    /**
     * Generates book recommendations for a patron based on their borrowing history.
     * Algorithm:
     * 1. Find books by authors the patron has borrowed before
     * 2. Find books in similar publication years
     * 3. Combine and rank by relevance
     */
    public List<Book> getRecommendations(String patronId, int maxRecommendations) {
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            logger.warning("Recommendation requested for non-existent patron: " + patronId);
            return new ArrayList<>();
        }
        
        List<String> borrowedISBNs = patron.getBorrowingHistory();
        if (borrowedISBNs.isEmpty()) {
            logger.info("No borrowing history for patron: " + patronId);
            // Return popular books or new arrivals
            return getPopularBooks(maxRecommendations);
        }
        
        // Get books the patron has borrowed
        Set<String> borrowedAuthors = new HashSet<>();
        Set<Integer> publicationYears = new HashSet<>();
        
        for (String isbn : borrowedISBNs) {
            Book book = bookRepository.getBookByIsbn(isbn);
            if (book != null) {
                borrowedAuthors.add(book.getAuthor());
                publicationYears.add(book.getPublicationYear());
            }
        }
        
        // Find similar books
        Map<Book, Integer> bookScores = new HashMap<>();
        List<Book> allBooks = bookRepository.getAllBooks();
        
        for (Book book : allBooks) {
            // Skip books already borrowed
            if (borrowedISBNs.contains(book.getIsbn())) {
                continue;
            }
            
            // Skip unavailable books
            if (!book.isAvailable()) {
                continue;
            }
            
            int score = 0;
            
            // Higher score for books by same author
            if (borrowedAuthors.contains(book.getAuthor())) {
                score += 10;
            }
            
            // Medium score for books in similar publication years (±5 years)
            for (Integer year : publicationYears) {
                if (Math.abs(book.getPublicationYear() - year) <= 5) {
                    score += 5;
                    break;
                }
            }
            
            if (score > 0) {
                bookScores.put(book, score);
            }
        }
        
        // Sort by score and return top recommendations
        List<Book> recommendations = bookScores.entrySet().stream()
                .sorted(Map.Entry.<Book, Integer>comparingByValue().reversed())
                .limit(maxRecommendations)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        
        logger.info(String.format("Generated %d recommendations for patron %s", 
            recommendations.size(), patronId));
        
        return recommendations;
    }
    
    /**
     * Returns popular books (books borrowed by multiple patrons).
     */
    private List<Book> getPopularBooks(int maxBooks) {
        Map<String, Integer> bookPopularity = new HashMap<>();
        List<Patron> allPatrons = patronRepository.getAllPatrons();
        
        for (Patron patron : allPatrons) {
            for (String isbn : patron.getBorrowingHistory()) {
                bookPopularity.put(isbn, bookPopularity.getOrDefault(isbn, 0) + 1);
            }
        }
        
        return bookPopularity.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(maxBooks)
                .map(entry -> bookRepository.getBookByIsbn(entry.getKey()))
                .filter(Objects::nonNull)
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
    
    /**
     * Gets recommendations based on collaborative filtering
     * (books borrowed by patrons with similar reading preferences).
     */
    public List<Book> getCollaborativeRecommendations(String patronId, int maxRecommendations) {
        Patron patron = patronRepository.getPatronById(patronId);
        if (patron == null) {
            return new ArrayList<>();
        }
        
        Set<String> patronBooks = new HashSet<>(patron.getBorrowingHistory());
        Map<String, Integer> recommendedBooks = new HashMap<>();
        
        // Find patrons with overlapping reading preferences
        for (Patron otherPatron : patronRepository.getAllPatrons()) {
            if (otherPatron.getPatronId().equals(patronId)) {
                continue;
            }
            
            Set<String> otherPatronBooks = new HashSet<>(otherPatron.getBorrowingHistory());
            Set<String> intersection = new HashSet<>(patronBooks);
            intersection.retainAll(otherPatronBooks);
            
            // If they share at least one book, recommend other patron's books
            if (intersection.size() > 0) {
                for (String isbn : otherPatronBooks) {
                    if (!patronBooks.contains(isbn)) {
                        recommendedBooks.put(isbn, 
                            recommendedBooks.getOrDefault(isbn, 0) + intersection.size());
                    }
                }
            }
        }
        
        return recommendedBooks.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(maxRecommendations)
                .map(entry -> bookRepository.getBookByIsbn(entry.getKey()))
                .filter(Objects::nonNull)
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }
}

