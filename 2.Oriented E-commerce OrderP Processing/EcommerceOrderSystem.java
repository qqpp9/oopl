import java.util.Scanner;


class Product {
    String productName;
    double price;
    int quantity;
    double lineTotal;

    public Product(String name, double price, int qty) {
        this.productName = name;
        this.price = price;
        this.quantity = qty;
        this.lineTotal = this.price * this.quantity;
    }

    public Product() {
        this.productName = "";
        this.price = 0.0;
        this.quantity = 0;
        this.lineTotal = 0.0;
    }

    public void inputDetails(Scanner scanner) {
        System.out.println("\n--- Enter Manual Product Details ---");
        System.out.print("Enter Product Name: ");
        this.productName = scanner.nextLine();
        System.out.print("Enter Price per Unit: ");
        this.price = scanner.nextDouble();
        System.out.print("Enter Quantity: ");
        this.quantity = scanner.nextInt();
        scanner.nextLine(); 
        this.lineTotal = this.price * this.quantity;
    }

    public void displayLine() {
        System.out.printf("%-20s %-10.2f %-10d %-10.2f\n", productName, price, quantity, lineTotal);
    }
}

public class EcommerceOrderSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== E-commerce Order Processing System ===");

        Product p1 = new Product("Wireless Mouse", 250.00, 2);

        Product p2 = new Product();
        p2.inputDetails(scanner);

        double grossTotal = p1.lineTotal + p2.lineTotal;
        double discount = 0.0;
        double threshold = 500.0;

        if (grossTotal > threshold) {
            discount = grossTotal * 0.10;
        }

        double netTotal = grossTotal - discount;

        System.out.println("\n==================================================");
        System.out.println("                PURCHASE INVOICE                 ");
        System.out.println("==================================================");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Item Name", "Price", "Qty", "Total");
        System.out.println("--------------------------------------------------");
        
        p1.displayLine();
        p2.displayLine();

        System.out.println("--------------------------------------------------");
        System.out.printf("%-41s %-10.2f\n", "Gross Subtotal:", grossTotal);
        
        if (discount > 0) {
            System.out.printf("%-41s -%-9.2f\n", "Discount (10% off):", discount);
        }
        
        System.out.println("--------------------------------------------------");
        System.out.printf("%-41s %-10.2f\n", "GRAND TOTAL:", netTotal);
        System.out.println("==================================================");
        System.out.println("      Thank you for shopping with us!      ");

        scanner.close();
    }
}