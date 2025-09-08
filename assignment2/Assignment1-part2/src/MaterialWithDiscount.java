// Derived class for material with discount
public class MaterialWithDiscount extends Material {
    double discount;

    // Constructor
    public MaterialWithDiscount(String name, double price, int quantity, double discount) {
        super(name, price, quantity); // Call parent constructor
        this.discount = discount;
    }

    // Override calculateTotal method to apply discount
    @Override
    public double calculateTotal() {
        double total = super.calculateTotal();
        return total - (total * discount / 100);
    }
}
