// BookController.java
// D. Singletary
// 11/20/24
// Book controller component in MVC example
//
// Justin Cope
// 12/10/26
// Added test cases: more authors, empty strings, duplicates, missing IDs

package edu.cop3330c.bookmanager;

import java.util.List;

// BookController is where our business logic can be found
public class BookController {

    private final BookRepository repository;

    public BookController() {
        this.repository = new BookRepository();
        // Set up the database
        this.repository.initializeDatabase();
    }

    public void addBook(String title, String author) {
        Book book = new Book(null, title, author);
        repository.save(book);
        if (book.getId() != null) { // ID is set only if the insert succeeded
            System.out.println("Book added: " + book);
        } else {
            System.out.println("Book NOT added: " + book);
        }
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBookById(Long id) {
        return repository.findById(id);
    }

    public void deleteBook(Long id) {
        Book book = repository.findById(id);
        if (book != null) {
            repository.delete(book);
            System.out.println("Book deleted: " + book);
        } else {
            System.out.println("Book with ID " + id + " not found.");
        }
    }

    public static void main(String[] args) {
        BookController controller = new BookController();

        // Add books (different titles and authors)
        System.out.println("--- Add books ---");
        controller.addBook("Effective Java", "Joshua Bloch");
        controller.addBook("Clean Code", "Robert C. Martin");
        controller.addBook("Head First Design Patterns", "Eric Freeman");

        // Edge cases
        System.out.println("\n--- Edge cases ---");
        controller.addBook("Clean Code", "Robert C. Martin"); // duplicate title
        controller.addBook("", "");                           // empty strings
        controller.addBook("Anonymous Notes", null);          // no author
        controller.addBook(null, "No Title");                 // null title (NOT NULL column)

        // List all books
        System.out.println("\n--- List all books ---");
        for (Book b : controller.getAllBooks()) {
            System.out.println(b);
        }

        // Find a book by ID
        System.out.println("\n--- Find by ID ---");
        Book book = controller.getBookById(1L);
        System.out.println("Found Book: " + book);
        System.out.println("Found Book (ID 99): " + controller.getBookById(99L));

        // Delete a book
        System.out.println("\n--- Delete ---");
        controller.deleteBook(1L);
        controller.deleteBook(1L);   // already deleted
        controller.deleteBook(99L);  // never existed

        System.out.println("\n--- Books after deletion ---");
        for (Book b : controller.getAllBooks()) {
            System.out.println(b);
        }
    }
}
