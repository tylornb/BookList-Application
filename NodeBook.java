/**
*NodeBook.java
*Represents a node in a linked list that stores a book object and a reference to the next node.
*implements Comparable for ordering based on the books ISBN
*@author Nadamoto-Beller, Tylor
*/
public class NodeBook implements NodeBookInterface, Comparable<NodeBook> {
   private Book book;
   private NodeBook next;
   
   /**
   *constructs a new NodeBook containing the given book
   *@param book the book object to store in this node
   */
   public NodeBook(Book book) {
      this.book = book;
      this.next = null;
   }
   
   /**
   *Returns the book stored in this node
   *@return the book object
   */
   public Book getBook() {
      return this.book;
   }
   
   /**
   *sets the book stored in this node
   *@param book the book object to set
   */
   public void setBook(Book book) {
      this.book = book;
   }
   
   /**
   *returns the next node in the list
   *@return the next NodeBook
   */
   public NodeBook getNext() {
      return this.next;
   }
   
   /**
   *sets the next node in the list
   *@param next the next NodeBook to link to
   */
   public void setNext(NodeBook next) {
      this.next = next;
   }
   
   /**
   *Compares this node to another NodeBook based on the books ISBN.
   *@param other the other NodeBook to compare to
   *@return a negative integer, zero, or positive integer if this nodes book is less than, equal to, or greater than the other nodes book.
   */
   public int compareTo(NodeBook other) {
      return this.book.compareTo(other.getBook());
   }
}