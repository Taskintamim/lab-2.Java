class Book {
    String title, author;
    double price;
    boolean isAvailable;
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
        isAvailable = true;
    }
    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book already borrowed!");
        }
    }
    void returnBook() {
        isAvailable = true;
        System.out.println("Book returned.");
    }
    void display() {
        System.out.println(title + " by " + author + " | Price: " + price + " | Available: " + isAvailable);
    }
}
public class LabExercise12 {
    public static void main(String[] args) {
        Book b = new Book("Effective Java", "Joshua Bloch", 850.0);
        b.display();
        b.borrowBook();
        b.display();
        b.returnBook();
        b.display();
    }
}