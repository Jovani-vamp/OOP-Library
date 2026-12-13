package De06.librarysystem.main;

import De06.librarysystem.commands.LoadGUI;
import De06.librarysystem.commands.ListBooks;
import De06.librarysystem.commands.AddBook;
import De06.librarysystem.commands.AddPatron;
import De06.librarysystem.commands.ListPatrons;
import De06.librarysystem.commands.ShowPatrons;
import De06.librarysystem.commands.ShowPatrons;
import De06.librarysystem.commands.Command;
import De06.librarysystem.commands.Help;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class CommandParser {
    
    public static Command parse(String line) throws IOException, LibraryException {
        try {
            String[] parts = line.split(" ", 3);
            String cmd = parts[0];
            // TODO: Link your implemented features to commands here 
            if (cmd.equals("addbook")) {
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Title: ");
                String title = br.readLine();
                System.out.print("Author: ");
                String author = br.readLine();
                System.out.print("Publication Year: ");
                String publicationYear = br.readLine();
                
                return new AddBook(title, author, publicationYear);
            } else if (cmd.equals("addpatron")) {
                // same pattern as addbook: ask for each detail, then build the command
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Name: ");
                String name = br.readLine();
                System.out.print("Phone: ");
                String phone = br.readLine();
                return new AddPatron(name, phone);
            } else if (cmd.equals("loadgui")) {
                return new LoadGUI();
            } else if (parts.length == 1) {
                if (line.equals("listbooks")) {
                    return new ListBooks();
                } else if (line.equals("listpatrons")) {
                    return new ListPatrons();          // listpatrons has no arguments
                } else if (line.equals("help")) {
                    return new Help();
                }
            } else if (parts.length == 2) {
                int id = Integer.parseInt(parts[1]);
                if (cmd.equals("showbook")) {
                    // Person B adds this line
                } else if (cmd.equals("showpatron")) {
                    return new ShowPatrons(id);         // showpatron <id>
                }
            } else if (parts.length == 3) {
                int patronID = Integer.parseInt(parts[1]);
                int bookID = Integer.parseInt(parts[2]);
                if (cmd.equals("borrow")) {
                    // Person C adds these
                } else if (cmd.equals("renew")) {
                    
                } else if (cmd.equals("return")) {
                    
                }
            }
        } catch (NumberFormatException ex) {
        }
        throw new LibraryException("Invalid command.");
    }
}