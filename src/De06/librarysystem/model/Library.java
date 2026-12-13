package De06.librarysystem.model;

import java.util.*;

public class Library {
    
    private final int loanPeriod = 7;
    private final Map<Integer, Patron> patrons = new TreeMap<>();   // TreeMap keeps patrons sorted by id
    private final Map<Integer, Book> books = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }

    public Book getBookByID(int id) throws De06.librarysystem.main.LibraryException {
        if (!books.containsKey(id)) {
            throw new De06.librarysystem.main.LibraryException("There is no such book with that ID.");
        }
        return books.get(id);
    }

    // finds a patron by id, or throws if there isn't one
    public Patron getPatronByID(int id) throws De06.librarysystem.main.LibraryException {
        if (!patrons.containsKey(id)) {
            throw new De06.librarysystem.main.LibraryException("There is no such patron with that ID.");
        }
        return patrons.get(id);
    }

    // a new method (the Javadoc lists it): all patrons, as a read-only list
    public List<Patron> getPatrons() {
        List<Patron> out = new ArrayList<>(patrons.values());
        return Collections.unmodifiableList(out);
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    // adds a patron, but refuses a duplicate id (same pattern as addBook)
    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getId())) {
            throw new IllegalArgumentException("Duplicate patron ID.");
        }
        patrons.put(patron.getId(), patron);
    }
}