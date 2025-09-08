// Base class for school materials
public class Material {
    String name;
    double price;
    int quantity;

    // Constructor
    public Material(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total
    public double calculateTotal() {
        return price * quantity;
    }
}