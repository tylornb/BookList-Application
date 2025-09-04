//Author: Blanca Polo
//Summer 2025

public interface SortedBooksInterface{

  
  /**
  * This method will add Book into the linked list 
  * by directly inserting it into the correct position in order by ISBN
  * @param Book b to add into the list
  * @return boolean true if the Book was added
  *     false if the Book ISBN was duplicated therefore not added
  */
   abstract boolean insertInOrder(Book b);
   
  /**
   * removes a given book from the sorted list
   * based on its ISBN.
   * or it calls another method with different parameters/return values to do it
   * 
   * @param int isbn of the book to be removed
   * @return boolean true if the book was inserted, false if it wasn't
   */
   abstract boolean removeBook (int isbn);
  
   
   /**
   * This method recursively prints the list in ascending order,
   * OR
   * It may call another method with different parameters/return values
   * to do it recursively as well.
   * It must use recursion.
   * @param none
   * @return String to be used to print into a GUI element.
   */
   abstract String printList( );
     
   
   
   /**
   * this method recursively prints books 
   * that are more expensive than the given price
   * It must use recursion
   * @param price
   * @return String to be used to print into a GUI element.
   */   
   abstract String printMoreThanPrice(double price);
      
} //ends interface


