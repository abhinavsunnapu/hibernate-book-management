package com.librarybookmanagament.bookmanagement;

import java.util.Scanner;
import java.util.*;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	 Scanner sc = new Scanner(System.in);
         BookDAO dao = new BookDAO();

         int choice;
         
         do {
             System.out.println("\n===== Book MANAGEMENT =====");

             System.out.println("1. Add Student data");
             System.out.println("2. View Student data");
             System.out.println("3. View All data");
             System.out.println("4. update data by id");
             System.out.println("5. Delete Student data");
             System.out.println("6. Exit");
             System.out.print("Enter your choice: ");

             choice = sc.nextInt();

             switch (choice) {

             case 1:
                 System.out.print("Enter Book Id: ");
                 int id = sc.nextInt();

                 sc.nextLine();

                 System.out.print("Enter Book title: ");
                 String title = sc.nextLine();
                 
                 System.out.print("Enter Book author: ");
                 String author = sc.nextLine();
                 
                 System.out.print("Enter Book category: ");
                 String category = sc.nextLine();
                 
                 System.out.print("Enter book price: ");
                 int price=sc.nextInt();
                 
                 System.out.println("Enter no of copies of book");
                 int no_of_copies  = sc.nextInt();
                 
                 Book b = new Book(id, title,author,category,price,no_of_copies);
                 dao.save(b);

               
                 break;

             case 2:
                 System.out.print("Enter Book ID: ");
                 id = sc.nextInt();

                 Book book = dao.getBook(id);

                 if (book != null)
                     System.out.println(book);
                 else
                     System.out.println("book Not Found");

                 break;

             case 3:
                 List<Book> bb = dao.getAllBooks();

                 if (bb.isEmpty()) {
                     System.out.println("No data Found");
                 } else {
                     bb.forEach(System.out::println);
                 }

                 break;

             case 4:
                 System.out.print("Enter Book ID to Update: ");
                 id = sc.nextInt();

                 Book updateBook = dao.getBook(id);

                 if (updateBook!= null) {

                    

                     System.out.print("Enter Book title: ");
                     String title1 = sc.nextLine();
                     
                     System.out.print("Enter Book author: ");
                     String author1 = sc.nextLine();
                     
                     System.out.print("Enter Book category: ");
                     String category1 = sc.nextLine();
                     
                     System.out.print("Enter book price: ");
                     int price1=sc.nextInt();
                     
                     System.out.println("Enter no of copies of book");
                     int no_of_copies1=sc.nextInt();

                     updateBook.setTitle(title1);
                     updateBook.setAuthor(author1);
                     updateBook.setCategory(category1);
                     updateBook.setPrice(price1);
                     updateBook.setAvailabelcopies(no_of_copies1);

                     dao.update(updateBook);

                     System.out.println("Book data Updated Successfully");
                 } else {
                     System.out.println("Book Not Found");
                 }

                 break;

             case 5:
                 System.out.print("Enter Book ID to Delete: ");
                 id = sc.nextInt();

                 dao.delete(id);

                 System.out.println("Book data Deleted Successfully");
                 break;

             case 6:
                 System.out.println("Thank You...");
                 break;

             default:
                 System.out.println("Invalid Choice");
             }

         } while (choice != 6);

         sc.close();
    }
}

