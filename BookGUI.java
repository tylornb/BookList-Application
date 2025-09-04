import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


/**
*BookGUI.java
*A graphical user interface for managing a sorted book list.
*Lets user add, remove, and display books based on ISBN and price.
*@author Nadamoto-Beller, Tylor
*/
public class BookGUI extends JFrame {
   private JTextField isbnField;
   private JTextField titleField;
   private JTextField priceField;
   private JTextField priceThresholdField;
   private JTextArea outputArea;
   private BookList bookList;
   
   /**
   *Constructs the book GUI, setting up the layout, componenets, and event listeners.
   */
   public BookGUI() {
      bookList = new BookList();
      
      
      //frame
      setTitle("Book List GUI");
      setSize(500,400);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setLayout(new BorderLayout());
      
      //top input panel
      JPanel inputPanel = new JPanel(new GridLayout(4,2));
      inputPanel.add(new JLabel("ISBN:"));
      isbnField = new JTextField(10);
      inputPanel.add(isbnField);
      
      inputPanel.add(new JLabel("Title:"));
      titleField = new JTextField(10);
      inputPanel.add(titleField);
      
      inputPanel.add(new JLabel("Price:"));
      priceField = new JTextField(10);
      inputPanel.add(priceField);
   
       
      add(inputPanel, BorderLayout.NORTH);
    
      
      //button panel
      JPanel buttonPanel = new JPanel(new FlowLayout());
      JButton addButton = new JButton("Add Book");
      JButton listButton = new JButton("Print All");
      JButton expensiveButton = new JButton("Show Books Over: ");
      JLabel dollarLabel = new JLabel ("$");
      
      priceThresholdField = new JTextField(10);
      
      JButton removeButton = new JButton("Remove Book");
      buttonPanel.add(removeButton);
      
      buttonPanel.add(addButton);
      buttonPanel.add(listButton);
      buttonPanel.add(expensiveButton);
      buttonPanel.add(dollarLabel);
      buttonPanel.add(priceThresholdField);
   
      add(buttonPanel, BorderLayout.CENTER);
      
      //output area
      outputArea = new JTextArea(10, 40);
      outputArea.setEditable(false);
      JScrollPane scrollPane = new JScrollPane(outputArea);
      JPanel outputPanel = new JPanel(new BorderLayout());
      JButton clearOutputButton = new JButton("Clear");
      clearOutputButton.addActionListener(new ClearOutputListener());
      JPanel clearPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
      clearPanel.add(clearOutputButton);
      outputPanel.add(clearPanel, BorderLayout.NORTH);
      outputPanel.add(scrollPane, BorderLayout.CENTER);
      add(outputPanel, BorderLayout.SOUTH);
      
      //Event Listeners
      addButton.addActionListener(new AddBookListener());
      listButton.addActionListener(new ListBooksListener());
      expensiveButton.addActionListener(new ExpensiveBooksListener());
      removeButton.addActionListener(new RemoveBookListener());
   }
    /**
    *Adds a book to the list based on the user inputs.
    *Displays appropriate messages for errors.
    */
   private class AddBookListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         try {
            int isbn = Integer.parseInt(isbnField.getText().trim());
            String title = titleField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            
            Book b = new Book(isbn, title, price);
            boolean added = bookList.insertInOrder(b);
            if (added) {
               JOptionPane.showMessageDialog(BookGUI.this, "Book added successfully");
               isbnField.setText("");
               titleField.setText("");
               priceField.setText("");
            } else {
               JOptionPane.showMessageDialog(BookGUI.this, "Duplicate ISBN, book not added.");
            }
         } catch (BookException ex) {
            JOptionPane.showMessageDialog(BookGUI.this, "Error: " + ex.getMessage());
         }catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(BookGUI.this, "Invalid input: ISBN and price must be numbers.");
         } 
      }
   }
   
   /**
   *Displays all books currently in the list using the output area
   */
   private class ListBooksListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         outputArea.setText(bookList.printList());
      }
   }
   
   /**
   *Displays book with price higher than the threshold set by the user
   */
   private class ExpensiveBooksListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         try {
            double threshold = Double.parseDouble(priceThresholdField.getText().trim());
            outputArea.setText(bookList.printMoreThanPrice(threshold));
         } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(BookGUI.this, "Please enter a valid number for the price threshold");
         }
      }
   }
   
   /**
   *Clears the output area
   */
   private class ClearOutputListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         outputArea.setText("");
      }
   }
   
   /**
   *removes a book from the list based on the ISBN entered by the user.
   */
   private class RemoveBookListener implements ActionListener {
      public void actionPerformed(ActionEvent e) {
         try {
            int isbn = Integer.parseInt(isbnField.getText().trim());
            boolean removed = bookList.removeBook(isbn);
            if (removed) {
               JOptionPane.showMessageDialog(BookGUI.this, "Book with ISBN " + isbn + " has been removed");
            } else {
               JOptionPane.showMessageDialog(BookGUI.this, "No book found with ISBN " + isbn);
            }
            isbnField.setText("");
         } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(BookGUI.this, "Please enter a valid ISBN number");
         }
      }
   }
   
   /**
   *Launches the GUI.
   */
   public static void main(String[] args) {
      BookGUI frame = new BookGUI();
      frame.setVisible(true);
   }
}