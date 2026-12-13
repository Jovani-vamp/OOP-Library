package De06.librarysystem.data;

import java.io.IOException;

import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Library;

public interface DataManager {
    
    public static final String SEPARATOR = "::";
    
    public void loadData(Library library) throws IOException, LibraryException;
    public void storeData(Library library) throws IOException;
}
 