package De06.librarysystem.model;

import De06.librarysystem.main.LibraryException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private final List<Book> books = new ArrayList<>();   // books this patron has borrowed
    
    // constructor: saves the three details when a Patron is created
    public Patron(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // getters and setters let other classes read and change the private fields
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // read-only view, so outside code can't add or remove borrowed books directly
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }
    
    // Person C's methods, leave these alone
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void returnBook(Book book) throws LibraryException {
        // TODO: implementation here
    }
    
    // adds a book to the borrowed list (used when loading loans from the file)
    public void addBook(Book book) {
        books.add(book);
    }
}