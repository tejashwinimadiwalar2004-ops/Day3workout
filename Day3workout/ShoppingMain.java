// Parent Class
class Product {

    // Private variables (Encapsulation)
    private String productName;
    private double price;

    // Constructor
    Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    // Getter methods
    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    // Method to calculate discount (default)
    double calculateDiscount() {
        return price;   // No discount
    }
}

// Electronics subclass
class Electronics extends Product {

    Electronics(String productName, double price) {
        super(productName, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.90;   // 10% discount
    }
}

// Clothing subclass
class Clothing extends Product {

    Clothing(String productName, double price) {
        super(productName, price);
    }

    @Override
    double calculateDiscount() {
        return getPrice() * 0.80;   // 20% discount
    }
}

// Main Class
public class ShoppingMain {
    public static void main(String[] args) {

        // Polymorphism
        Product p1 = new Electronics("Laptop", 50000);
        Product p2 = new Clothing("T-Shirt", 2000);

        System.out.println(p1.getProductName() + " Final Price: ₹" + p1.calculateDiscount());
        System.out.println(p2.getProductName() + " Final Price: ₹" + p2.calculateDiscount());
    }
}
