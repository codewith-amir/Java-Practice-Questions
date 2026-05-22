package Bookstore;


class Book {
    String title;
    double price;
    String author;

    // Constructor 1 — sirf title
    Book(String title) {
        this(title,0.0); // Constructor 2 ko call kar raha hai
    }

    // Constructor 2 — title aur price
    Book(String title, double price) {
        this(title, price, "Unknown"); // Constructor 3 ko call kar raha hai
    }

    // Constructor 3 — teeno fields (main constructor)
    Book(String title, double price, String author) {
        this.title = title;
        this.price = price;
        this.author = author;
    }

    // Info display karna
    public void displayBook() {
        System.out.println("Title  : " + title);
        System.out.println("Price  : " + price);
        System.out.println("Author : " + author);
        System.out.println("-------------------");
    }
}
