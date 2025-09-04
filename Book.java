/*
 * Book.java
 * Will Store the ISBN and Name of a book.
 * @Author: Blanca Polo
*/

public class Book {
   private int isbn=0;
   private String title="";
   private double price;
   /**
   *Constructs a  new Book with the ISBN, title, and price.
   *
   *@param price the price of the book (non negative)
   *@param title the title of the book (more than 2 characters)
   *@param isbn the books ISBN number (must be between 100 and 1000)
   *@throws BookException is parameters are invalid
   */
   public Book(int isbn, String title, double price)throws BookException{
      this.setIsbn(isbn);
      this.setTitle(title);
      this.setPrice(price);
   }
   /**
   *Sets the title of the book
   *@param newTitle the new title to set
   *throws BookException if the title is not more than 2 characters
   */
   public void setTitle(String newTitle)throws BookException{
      if(newTitle.trim( ).length( )>2){
         this.title=newTitle;
      }
      else{
         BookException be = new BookException( );
         be.setMessage("Book title is too short\n");
         throw be;
      }
   }
   /**
   *Sets the books ISBN 
   *@param newIsbn the new ISBN to set
   *@throws BookException is the ISBN is out of range
   */
   public void setIsbn(int newIsbn)throws BookException{
      if(newIsbn>=100 && newIsbn <=1000){
         this.isbn=newIsbn;
      }
      else{
         BookException be = new BookException( );
         be.setMessage("ISBN is not in range 100-1000\n");
         throw be;        
      }
   }
   /**
   *returns the books ISBN
   *@return the ISBN
   */
   public int getIsbn() {
      return this.isbn; 
   }
   /**
   *returns a string that represents the book
   *@return a formatted string with book details
   */
   public String toString( ){
      String s = "";
      s = "Title: " + this.title;
      s = s + "\nISBN: "+ this.isbn +"\n";
      s = s + "\nPrice: $" + String.format("%.2f", this.price) + "\n";
      s = s + "-----------------------------\n";
      return s;
   }   
   /**
   *Returns the books title.
   *@return the title of the book
   */
   public String getTitle( ){
      return this.title;
   }
   /**
   *Compares this book to another object for equality.
   *Considered equal if the books share an ISBN.
   *@param obj the object to compare with
   *@return true if the objects are equal, false otherwise.
   */
   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } 
      if (obj == null || getClass() != obj.getClass()) {
         return false;
      }
      Book other = (Book) obj;
      return this.isbn == other.isbn;
   }
   /**
   * Compares this book to another based on ISBN
   *@param other the other book to compare to
   *@return -1 if this ISBN is less, 1 if this ISBN is greater, 0 if ISBN's are equal
   */
   public int compareTo(Book other) {
      if (this.isbn < other.isbn) {
         return -1;
      } else if (this.isbn > other.isbn) {
         return 1;
      } else {
         return 0;
      }
   }
   /**
   *Sets the price of the book
   *@param price the price to set (non negative)
   *@throws BookException uf the price is negative
   */
   public void setPrice(double price) throws BookException {
      if (price >= 0) {
         this.price = price;
      } else {
         BookException be = new BookException();
         be.setMessage("Price must be non-negative\n");
         throw be;
      }
   }
   /**
   *returns the books price
   *@return the price of the book
   */
   public double getPrice() {
      return this.price;
   }
   
}  //closes class







 
 
 

 /*
 * Book.java
 * Will Store the ISBN and Name of a book.
 * @Author: Blanca Polo
*/

/*

public class Book  implements Comparable{
   private int isbn=0;
   private String title="";
   
   public Book(int isbn, String title)throws Exception{
        this.setIsbn(isbn);
        this.setTitle(title);

      }
   
   //override abstract method compareTo(Object) in Comparable   
   public int compareTo(Object o){
     Book otherBook = (Book)o; //typecasting
     //Object calling the method is less than the parameter
     if(this.getISBN( ) < otherBook.getISBN( )) return -1;
     //Object calling the method is greater than the parameter
     if(this.getISBN( ) > otherBook.getISBN( )) return 1;
     //Object calling the method is equal to the parameter
     return 0;
   } 
     

   public String getTitle(){
      return this.title;
      }

   public int getISBN(){
      return this.isbn;
      }
      
   public void setTitle(String newTitle)throws Exception{
      if(newTitle.trim( ).length( )>4){
         this.title=newTitle;
         }
      else{
         BookException be = new BookException( );
         be.setMessage("Book title is too short\n");
         throw be;
          }
    }
      
      
      
   public void setIsbn(int newIsbn)throws Exception{
      if(newIsbn>100 && newIsbn <1000){
         this.isbn=newIsbn;
         }
      else{
         BookException be = new BookException( );
         be.setMessage("ISBN is not in range 100-1000\n");
         throw be;        
      }
   }
   
   public String toString( ){
     String s = "";
     s = "Title: " + this.title;
     s = s+ "\nISBN: "+ this.isbn +"\n";
     return s;
   }  
   
   
 }  //closes class  
 
 **/