# Library Management System

A comprehensive Library Management System implemented in Java, demonstrating Object-Oriented Programming principles, SOLID design principles, and design patterns.

## Features

### Core Requirements
- **Book Management**: Add, remove, update, and search books by title, author, or ISBN
- **Patron Management**: Add, remove, update patrons and track borrowing history
- **Lending Process**: Checkout and return books with transaction tracking
- **Inventory Management**: Track available and borrowed books

### Optional Extensions
- **Multi-branch Support**: Manage multiple library branches and transfer books between them
- **Reservation System**: Reserve unavailable books with automatic notifications using Observer pattern
- **Recommendation System**: Generate book recommendations based on borrowing history and collaborative filtering

## Architecture

### Design Patterns Implemented

1. **Factory Pattern** (`LibraryFactory`)
   - Centralized creation of Book, Patron, and Branch objects
   - Automatic ID generation

2. **Observer Pattern** (`ReservationService`, `BookAvailabilityObserver`)
   - Notifies patrons when reserved books become available
   - Decouples notification logic from reservation management

3. **Strategy Pattern** (`SearchStrategy` and implementations)
   - Pluggable search algorithms (by title, author, ISBN)
   - Easy to extend with new search strategies

### SOLID Principles

- **Single Responsibility Principle**: Each class has one clear responsibility
  - `BookService`: Book management
  - `PatronService`: Patron management
  - `LendingService`: Lending operations
  - `ReservationService`: Reservation management
  - `RecommendationService`: Recommendation generation

- **Open/Closed Principle**: Strategy pattern allows extending search functionality without modifying existing code

- **Liskov Substitution Principle**: Strategy implementations are interchangeable

- **Interface Segregation Principle**: Interfaces are focused and specific

- **Dependency Inversion Principle**: Services depend on repositories (abstractions), not concrete implementations

### OOP Concepts

- **Encapsulation**: Private fields with public getters/setters
- **Inheritance**: Not explicitly used (favor composition), but interfaces demonstrate polymorphism
- **Polymorphism**: Strategy pattern and Observer pattern use interface-based polymorphism
- **Abstraction**: Interfaces for SearchStrategy, Observer, and Subject

### Data Structures Used

- **Map**: For efficient lookups (ISBN → Book, PatronID → Patron, etc.)
- **List**: For ordered collections (borrowing history, search results)
- **Set**: For unique collections (authors, borrowed books)
- **Stream API**: For functional programming and filtering

## Project Structure

```
src/main/java/library/
├── model/              # Domain models (Book, Patron, Branch, Transaction, Reservation)
├── repository/         # Data access layer
├── service/            # Business logic layer
├── pattern/            # Design pattern implementations
│   ├── factory/
│   ├── observer/
│   └── strategy/
├── exception/          # Custom exceptions
└── Main.java          # Demo application
```

## Building and Running

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (optional, for dependency management)

### Using Maven

```bash
# Compile the project
mvn clean compile

# Run the demo
mvn exec:java

# Or compile and run manually
javac -d target/classes -sourcepath src/main/java src/main/java/library/**/*.java
java -cp target/classes library.Main
```

### Manual Compilation

```bash
# Navigate to src/main/java
cd src/main/java

# Compile all Java files
javac library/**/*.java

# Run the main class
java library.Main
```

## Usage Example

The `Main.java` class demonstrates all features:

1. **Creating branches**: Multiple library branches
2. **Adding books**: Books with ISBN, title, author, publication year
3. **Adding patrons**: Library members with contact information
4. **Searching**: Find books by title, author, or ISBN
5. **Checkout/Return**: Lending operations with transaction tracking
6. **Reservations**: Reserve unavailable books
7. **Notifications**: Automatic notifications when books become available
8. **Book transfers**: Move books between branches
9. **Recommendations**: Get personalized book recommendations
10. **Borrowing history**: Track patron reading history

## Logging

The system uses Java's built-in logging framework (`java.util.logging`) to log:
- Important operations (add, update, delete)
- Errors and warnings
- Search queries and results
- Transaction events
- Reservation notifications

Log level is set to INFO by default.

## Exception Handling

Custom exceptions are used for better error handling:
- `BookNotFoundException`: When a book doesn't exist
- `PatronNotFoundException`: When a patron doesn't exist
- `BookUnavailableException`: When trying to checkout unavailable books
- `InvalidTransactionException`: When transaction operations are invalid

## Extensibility

The system is designed to be easily extensible:

1. **New Search Strategies**: Implement `SearchStrategy` interface
2. **New Observers**: Implement `Observer` interface for different notification methods
3. **New Recommendation Algorithms**: Extend `RecommendationService` with new methods
4. **New Entity Types**: Follow the repository-service pattern

## Future Enhancements

Potential improvements for a production system:
- Database persistence (currently in-memory)
- REST API layer
- Authentication and authorization
- Due dates and late fees
- Email/SMS notifications
- Advanced analytics and reporting
- Unit and integration tests

## Design Decisions

1. **No Inheritance for Models**: Used composition instead to keep models simple and focused
2. **Repository Pattern**: Separates data access from business logic
3. **Service Layer**: Encapsulates business rules and coordinates between repositories
4. **Factory Pattern**: Centralizes object creation and ID generation
5. **Strategy Pattern**: Makes search functionality easily extensible
6. **Observer Pattern**: Decouples notification system from reservation management

## Author

Library Management System - Assignment Implementation

## License

This project is for educational purposes.

