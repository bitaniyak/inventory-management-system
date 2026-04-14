import java.util.ArrayList;
import java.util.Scanner;

// Product Class: Represents a product in the inventory
class Product {
    private String name;
    private double price;
    private int quantity;
    private int lowStockThreshold;

    // Constructor
    public Product(String name, double price, int quantity, int lowStockThreshold) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.lowStockThreshold = lowStockThreshold;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getLowStockThreshold() {
        return lowStockThreshold;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void displayProductDetails() {
        System.out.printf("Name: %s | Price: %.2f | Quantity: %d | Low Stock Threshold: %d%n",
                name, price, quantity, lowStockThreshold);
    }

    // Check if the product is low on stock
    public boolean isLowStock() {
        return quantity < lowStockThreshold;
    }
}

// Inventory Class: Manages the list of products
class Inventory {
    private ArrayList<Product> products; // List of products in the inventory

    // Constructor
    public Inventory() {
        this.products = new ArrayList<>();
    }

    // Add a new product to the inventory
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    // Update stock levels for a product
    public void updateStock(String productName, int newQuantity) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                product.setQuantity(newQuantity);
                System.out.println("Stock updated successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    // Display all products
    public void displayAllProducts() {
        System.out.println("Current Inventory:");
        for (Product product : products) {
            product.displayProductDetails();
        }
    }

    // Display low-stock products
    public void displayLowStockProducts() {
        System.out.println("Low Stock Products:");
        for (Product product : products) {
            if (product.isLowStock()) {
                product.displayProductDetails();
            }
        }
    }
}

// Main Class: Entry point for the program
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        // Menu loop
        while (true) {
            System.out.println("\nInventory Management System");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock");
            System.out.println("3. Display All Products");
            System.out.println("4. Display Low Stock Products");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1: // Add Product
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    System.out.print("Enter low stock threshold: ");
                    int lowStockThreshold = scanner.nextInt();

                    Product product = new Product(name, price, quantity, lowStockThreshold);
                    inventory.addProduct(product);
                    break;

                case 2: // Update Stock
                    System.out.print("Enter product name: ");
                    String productName = scanner.nextLine();
                    System.out.print("Enter new quantity: ");
                    int newQuantity = scanner.nextInt();
                    inventory.updateStock(productName, newQuantity);
                    break;

                case 3: // Display All Products
                    inventory.displayAllProducts();
                    break;

                case 4: // Display Low Stock Products
                    inventory.displayLowStockProducts();
                    break;

                case 5: // Exit
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
