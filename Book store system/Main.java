package Bookstore;

import java.util.Scanner;

public class Main {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // User se title lo
	        System.out.print("Book 1 ka title likho: ");
	        String t1 = sc.nextLine();
	        Book b1 = new Book(t1); // Sirf title wala constructor

	        // User se title aur price lo
	        System.out.print("Book 2 ka title likho: ");
	        String t2 = sc.nextLine();
	        System.out.print("Book 2 ki price likho: ");
	        double p2 = sc.nextDouble();
	        sc.nextLine(); // leftover Enter saaf karo
	        Book b2 = new Book(t2, p2); // Title + price wala constructor

	        // User se teeno cheezein lo
	        System.out.print("Book 3 ka title likho: ");
	        String t3 = sc.nextLine();
	        System.out.print("Book 3 ki price likho: ");
	        double p3 = sc.nextDouble();
	        sc.nextLine(); // leftover Enter saaf karo
	        System.out.print("Book 3 ka author likho: ");
	        String a3 = sc.nextLine();
	        Book b3 = new Book(t3, p3, a3); // Teeno wala constructor

	        // Sab display karo
	        System.out.println("\n===== Book Store =====");
	        b1.displayBook();
	        b2.displayBook();
	        b3.displayBook();

	        sc.close(); // Scanner band karo jab kaam khatam ho
	    }


}
