package De06.librarysystem.commands;

import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Library;
import De06.librarysystem.model.Patron;
import java.time.LocalDate;
import java.util.List;

public class ListPatrons implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Patron> patrons = library.getPatrons();
        for (Patron patron : patrons) {
            System.out.println("Patron #" + patron.getId() + " - " + patron.getName()
                    + " (" + patron.getPhone() + ")");
        }
        // the Javadoc says to show the total at the end
        System.out.println(patrons.size() + " patron(s)");
    }
}