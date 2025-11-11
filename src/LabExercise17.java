class Product {
    int id;
    String name;
    double price;
    int quantity;
    Product(int i, String n, double p, int q) {
        id = i;
        name = n;
        price = p;
        quantity = q;
    }
    void addStock(int q) {
        quantity += q;
    }
    void sell(int q) {
        if (q <= quantity)
            quantity -= q;
        else
            System.out.println("Not enough stock!");
    }
    void display() {
        System.out.println(id + " - " + name + " | Stock: " + quantity + " | Price: " + price);
    }
}
public class LabExercise17 {
    public static void main(String[] args) {
        Product p = new Product(201, "Laptop", 85000, 10);
        p.sell(3);
        p.addStock(5);
        p.display();
    }
}