
class Book {
    String title;
    String author;
    double price;

    // Default constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book("Java Basics", "James", 450);
        Book b3 = new Book("Python Guide", "John");

        System.out.println("Default Constructor:");
        b1.display();

        System.out.println("Parameterized Constructor:");
        b2.display();

        System.out.println("Overloaded Constructor:");
        b3.display();
    }
}
