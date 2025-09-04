//Author: Blanca Polo
//Summer 2025

public interface NodeBookInterface{

 /*
  * You should create the constructor and any other
  * methods you may need.
  */
   
 /*   
  * Calls the Book.java toString( ) method
  * and returns the information from the Book
  * inside the node.
  */
   abstract String toString();
     
   /*
    * sets the next element to be the NodeBook n
    * @param NodeBook n, the node to be next in the list
    * @return none
    */
   abstract void setNext(NodeBook n);
      
   /*
    * @param none
    * @return the next NodeBook in the list
    */
   abstract NodeBook getNext();
   
   /*
    * @param none
    * @return the book inside the current node
    */
   abstract Book getBook();

}