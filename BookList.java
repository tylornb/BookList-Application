/**
*BookList.java
*A linked list that stores book objects in sorted order by ISBN
*@author Nadamoto-Beller, Tylor
*/
public class BookList implements SortedBooksInterface{
   private NodeBook head;
   
   /**
   *Constructs an empty BookList
   */
   public BookList() {
      this.head = null;
   }
   
   /**
   *Inserts a new book into the list in sorted order by ISBN.
   *Duplicates ISBNs are not allowed
   *@param b the book to insert
   *@return true if the book was inserted, false if a duplicate ISBN was found.
   */
   public boolean insertInOrder(Book b) {
      if (containsIsbn(b.getIsbn())) {
         return false;
      }
      NodeBook newNode = new NodeBook(b);
      head = insertRecursive(head, newNode);
      return true;
   
   }
   
   /**
   *Removes a book with the specified ISBN from the list.
   *@param isbn the ISBN of the book to remove
   *@return true if the book was found and removed, false otherwise
   */
   public boolean removeBook(int isbn) {
      if (head == null) {
         return false;
      }
      if (head.getBook().getIsbn() == isbn) {
         head = head.getNext();
         return true;
      }
      NodeBook previous = head;
      NodeBook current = head.getNext();
      while (current != null) {
         int currentIsbn = current.getBook().getIsbn();
         if (currentIsbn == isbn) {
            previous.setNext(current.getNext());
            return true;
         } else if (currentIsbn > isbn) {
            return false;
         }
         previous = current;
         current = current.getNext();
      }
      return false;
   }
   
   /**
   *Recursively prints all books in the list
   *@return a string containing all book details
   */
   public String printList() {
      return printListRecursive(head);
   }
   
   /**
   *Recursively prints book whose prices are greater than the given value.
   *@param price the price threshold
   *@return a string of all books costing more than the given price
   */
   public String printMoreThanPrice(double price) {
      return printMoreThanPriceRecursive(head, price);
   }
   
   /**
   *Recursively inserts a new node into the sorted list
   *@param current the current node
   *@param newNode the node to insert
   *@return the head node of the updated sublist
   */
   private NodeBook insertRecursive(NodeBook current, NodeBook newNode) {
      if (current == null) {
         return newNode;
      }
      if (newNode.compareTo(current) < 0) {
         newNode.setNext(current);
         return newNode;
      }
      current.setNext(insertRecursive(current.getNext(), newNode));
      return current;
   }
   
   /**
   *Recursively builds a string of all books in the list
   *@param current the current node
   *@return String of all book details
   */
   private String printListRecursive(NodeBook current) {
      if (current == null) {
         return "";
      }
      return current.getBook().toString() + printListRecursive(current.getNext());
   }
   
   /**
   *Recursively builds a string of books with prices above a threshold.
   *@param current the current node
   *@param price the minimum price
   *@return concatenated string of qualifying books
   */
   private String printMoreThanPriceRecursive(NodeBook current, double price) {
      if (current == null) {
         return "";
      }
      String rest = printMoreThanPriceRecursive(current.getNext(), price);
      if (current.getBook().getPrice() > price) {
         return current.getBook().toString() + rest;
      } else {
         return rest;
      }
   }
   
   /**
   *Checks whether a book with the given ISBN exists in the list
   *@param isbn the ISBN to search for
   *@return true if the ISBN exists, false otherwise
   */
   private boolean containsIsbn(int isbn) {
      NodeBook current = head;
      while (current != null) {
         if (current.getBook().getIsbn() == isbn) {
            return true;
         }
         current = current.getNext();
      }
      return false;
   }
}