package De06.librarysystem.commands;

import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Book;
import De06.librarysystem.model.Library;
import De06.librarysystem.model.Patron;
import java.time.LocalDate;

public class ShowPatrons implements Command {

    private final int patronId;

    public ShowPatrons(int patronId) {
        this.patronId = patronId;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // throws a LibraryException if there is no patron with this id
        Patron patron = library.getPatronByID(patronId);
        System.out.println("Patron #" + patron.getId() + " - " + patron.getName());
        System.out.println("Phone: " + patron.getPhone());
        System.out.println("Books on loan:");
        for (Book book : patron.getBooks()) {
            System.out.println("  " + book.getDetailsShort() + " (due " + book.getDueDate() + ")");
        }
        System.out.println("Total books on loan: " + patron.getBooks().size());
    }
}