package De06.librarysystem.commands;

import java.time.LocalDate;

import De06.librarysystem.gui.MainWindow;
import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Library;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 