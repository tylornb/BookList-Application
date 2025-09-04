/*
 * Author: Blanca Polo
 * this class will test that all the required methods 
 * are present both in the Book.java and in BookList.java
 */
public class BookListMethodTester{
   public static void main(String[ ] arg) throws Exception{
    
    //first testing correct info
                      //isbn, title price
      Book b1 = new Book(123, "Title1", 25.5);
      Book b2 = new Book(456, "fourfivesix", 78.8);
      Book b3 = new Book(333, "Titles33", 8);
     
      BookList bookList = new BookList( );
     
      
      System.out.println("\n\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\n");
     
      if(b1.equals(b2)) System.out.println("Equals method used: the same");
      else System.out.println("Equals method used: books are different");
     
      if(b1.compareTo(b2)== 0) System.out.println("CompareTo method used: the same");
      else {
         if(b1.compareTo(b2)< 0)
            System.out.println("CompareTo method used: "+ b1.getIsbn( ) + " < " + b2.getIsbn( ));
         if(b1.compareTo(b2)> 0)
            System.out.println("CompareTo method used: "+ b1.getIsbn( ) + " > " + b2.getIsbn( ));   
      }
     
     //Now working with the list
      System.out.println("\n\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\n");
     
             //adding books to the list
     
      bookList.insertInOrder(b1);
      bookList.insertInOrder(b2);
      bookList.insertInOrder(b3);
     
     
      System.out.println("Printing all books");
      System.out.println("verify that they are printing in order by ISBN");
      String printout ="";
      printout = bookList.printList( );
      System.out.println(printout);
     
      System.out.println("\nPrinting books with price > 20");
      printout = bookList.printMoreThanPrice(20);
      System.out.println(printout);
     
      //attempting to add another book with duplicate ISBN
      //it should not do it
      Book b4 = new Book(333, "Duplicate book", 11.8);
      boolean didit = true;
      didit = bookList.insertInOrder(b3);
      if(didit) System.out.println("Error, this is a duplicate ISBN, must fix");
      else System.out.println("correct, it did not add a duplicate book");
      
      didit = bookList.removeBook(987); //trying to remove a non-existent book
      if(didit) System.out.println("Error, book doesn't exist");
      else System.out.println("correct, spotted a non-existing book");
      
      didit = bookList.removeBook(456); //trying to remove a book
      if(didit) System.out.println("correct: removed a book");
      else System.out.println("ERROR: could not find an existing book");
      
      //you should add more cases to:
      //add books at the begining
      //add books at the end
      //add more books in the middle
      //remove from the front
      //remove from the end
      //test that proper exceptions are caught
   
   }
}