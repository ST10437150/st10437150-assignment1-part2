import java.util.Scanner;

public class SchoolPurchaseSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SCHOOL PURCHASE SYSTEM ===");

        // Array to store materials
        Material[] materials = new Material[10];
        int count = 0;

        boolean continueAdding = true;
        while (continueAdding && count < 10) {
            System.out.println("\n--- Add Material ---");
            System.out.print("Enter material name: ");
            String name = input.nextLine();

            System.out.print("Enter material price: ");
            double price = input.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            System.out.print("Has discount? (y/n): ");
            input.nextLine(); // Clear buffer
            String hasDiscount = input.nextLine();

            if (hasDiscount.equalsIgnoreCase("y")) {
                System.out.print("Enter discount percentage: ");
                double discount = input.nextDouble();
                input.nextLine(); // Clear buffer

                materials[count] = new MaterialWithDiscount(name, price, quantity, discount);
            } else {
                materials[count] = new Material(name, price, quantity);
            }

            count++;

            System.out.print("Add another material? (y/n): ");
            String response = input.nextLine();
            continueAdding = response.equalsIgnoreCase("y");
        }

        // Generate report
        System.out.println("\n=== PURCHASE REPORT ===");
        System.out.println("---------------------------------------------------");
        System.out.printf("%-20s %-10s %-10s %-10s%n", "Material", "Price", "Quantity", "Total");
        System.out.println("---------------------------------------------------");

        double totalOverall = 0;
        for (int i = 0; i < count; i++) {
            Material material = materials[i];
            double itemTotal = material.calculateTotal();
            totalOverall += itemTotal;

            if (material instanceof MaterialWithDiscount) {
                MaterialWithDiscount withDiscount = (MaterialWithDiscount) material;
                System.out.printf("%-20s $%-9.2f %-10d $%-9.2f (%.1f%% off)%n",
                        material.name, material.price, material.quantity,
                        itemTotal, withDiscount.discount);
            } else {
                System.out.printf("%-20s $%-9.2f %-10d $%-9.2f%n",
                        material.name, material.price, material.quantity, itemTotal);
            }
        }

        System.out.println("---------------------------------------------------");
        System.out.printf("OVERALL TOTAL: $ %.2f%n", totalOverall);
        System.out.println("===================================================");

        input.close();
    }
}