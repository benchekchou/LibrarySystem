package hamza.patient.net;

import hamza.patient.net.bookPackage.FictionBook;
import hamza.patient.net.bookPackage.Library;
import hamza.patient.net.bookPackage.NonFictionBook;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        FictionBook fictionBook = new FictionBook();
        fictionBook.setTitle("la boite merveille");
        fictionBook.setIsbn("123568SG");
        fictionBook.setAuthor("Ahmed Sefrioui");
        NonFictionBook nonFictionBook = new NonFictionBook();
        library.addBook(nonFictionBook);
        nonFictionBook.setAuthor("victor hugo");
        nonFictionBook.setIsbn("55678213SG");
        nonFictionBook.setTitle("le dernier jour d'un condamner ");
        library.addBook(fictionBook);
        library.allBookInTheLibrary();
    }
}