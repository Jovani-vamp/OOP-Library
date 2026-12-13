package De06.librarysystem.commands;

import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Library;
import De06.librarysystem.model.Patron;
import java.time.LocalDate;

public class AddPatron implements Command {

    private final String name;
    private final String phone;

    public AddPatron(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // new id = the highest existing id + 1 (patrons are sorted, so the last one is highest)
        int maxId = 0;
        if (library.getPatrons().size() > 0) {
            int lastIndex = library.getPatrons().size() - 1;
            maxId = library.getPatrons().get(lastIndex).getId();
        }
        Patron patron = new Patron(++maxId, name, phone);
        library.addPatron(patron);
        System.out.println("Patron #" + patron.getId() + " added.");
    }
}