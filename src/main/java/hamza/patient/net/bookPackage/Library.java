package hamza.patient.net.bookPackage;

import java.util.ArrayList;

public class Library {
   private ArrayList<Book> listBook=new ArrayList<>();

    public void allBookInTheLibrary(){
        for(Book book:listBook){
          System.out.println(  book.toString());
        }
    }
    public void addBook(Book Book){
        listBook.add(Book);
    }

}
