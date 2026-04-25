class Book {

    // Private variables (Encapsulation)
    private String title;
    private String author;
    private double price;

    // Constructor 1
    Book(String title) {
        this.title = title;
        this.author = "Unknown";
        this.price = 0.0;
    }

    // Constructor 2
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0;
    }

    // Constructor 3
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display details
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------");
    }
}

// Main Class
public class LibraryMain {
    public static void main(String[] args) {

        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Basics", "John");
        Book b3 = new Book("Data Structures", "Ravi", 550);

        b1.display();
        b2.display();
        b3.display();
    }
}
