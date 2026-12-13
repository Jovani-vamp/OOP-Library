package De06.librarysystem.data;

import java.io.IOException;

import De06.librarysystem.main.LibraryException;
import De06.librarysystem.model.Library;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // TODO: implementation here
    }

    @Override
    public void storeData(Library library) throws IOException {
        // TODO: implementation here
    }
}
 