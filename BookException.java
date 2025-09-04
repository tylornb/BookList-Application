/**
*Author: Blanca Polo
*Summer 2025
*BookException.Java
*Custom exception class for handling book related validation errors
*/

public class BookException extends Exception {
	
   private String message;
	/**
   *Returns the custom errror mesage
   *@return the error message
   */
   public String getMessage () {
   	
      return this.message;
   }
	/**
   *Sets the custom error message
   *@param msg the message to set
   */
   public void setMessage (String msg) {
   	
      this.message = msg;
   } 
}
