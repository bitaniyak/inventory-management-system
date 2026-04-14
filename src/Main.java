import java.util.ArrayList;
import java.util.Scanner;

// Product Class
class Product {
    private String name;
    private double price;
    private int quantity;
    private int lowStockThreshold;

    public Product(String name, double price, int quantity, int lowStockThreshold) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.lowStockThreshold = lowStockThreshold;
    }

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

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayProductDetails() {
        System.out.printf("Name: %s | Price: %.2f | Quantity: %d | Low Stock Threshold: %d%n",
                name, price, quantity, lowStockThreshold);  //format specifiers
    }

    public boolean isLowStock() {
        return quantity < lowStockThreshold;
    }
}

// Inventory Class
class Inventory {
    private ArrayList<Product> products;

    public Inventory() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    public void updateStock(String productName, int quantityChange, String newPriceInput) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                int updatedQuantity = product.getQuantity() + quantityChange;

                if (updatedQuantity < 0) {
                    System.out.println("Error: Stock cannot be reduced below zero!");
                    return;
                }

                product.setQuantity(updatedQuantity);

                if (!newPriceInput.isEmpty()) {
                    double newPrice = Double.parseDouble(newPriceInput);
                    product.setPrice(newPrice);
                    System.out.printf("Stock and price updated successfully! New quantity: %d, New price: %.2f%n",
                            updatedQuantity, newPrice);
                } else {
                    System.out.printf("Stock updated successfully! New quantity: %d, Price remains: %.2f%n",
                            updatedQuantity, product.getPrice());
                }
                return;
            }
        }
        System.out.println("Error: Product not found!");
    }

    public void sellProduct(String productName, int quantitySold) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(productName)) {
                if (product.getQuantity() >= quantitySold) {
                    product.setQuantity(product.getQuantity() - quantitySold);
                    System.out.printf("Sale processed successfully! Remaining quantity of '%s': %d%n",
                            product.getName(), product.getQuantity());

                    // Notify if product reaches low stock
                    if (product.isLowStock()) {
                        System.out.printf("Alert: '%s' has reached low stock! Remaining quantity: %d%n",
                                product.getName(), product.getQuantity());
                    }
                } else {
                    System.out.printf("Error: Insufficient stock for '%s'. Available quantity: %d%n",
                            product.getName(), product.getQuantity());
                }
                return;
            }
        }
        System.out.println("Error: Product not found!");
    }

    public void displayAllProducts() {
        System.out.println("Current Inventory:");
        for (Product product : products) {
            product.displayProductDetails();
        }
    }

    public void displayLowStockProducts() {
        System.out.println("Low Stock Products:");
        for (Product product : products) {
            if (product.isLowStock()) {
                product.displayProductDetails();
            }
        }
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.println("\nInventory Management System");
                System.out.println("1. Add Product");
                System.out.println("2. Update Stock and Price");
                System.out.println("3. Sell Product");
                System.out.println("4. Display All Products");
                System.out.println("5. Display Low Stock Products");
                System.out.println("6. Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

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

                    case 2: // Update Stock and Price
                        System.out.print("Enter product name: ");
                        String productName = scanner.nextLine();
                        System.out.print("Enter quantity change (use + or -): ");
                        int quantityChange = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        System.out.print("Enter new price (or press Enter to keep the current price): ");
                        String newPriceInput = scanner.nextLine();

                        inventory.updateStock(productName, quantityChange, newPriceInput);
                        break;

                    case 3: // Sell Product
                        System.out.print("Enter product name: ");
                        String soldProductName = scanner.nextLine();
                        System.out.print("Enter quantity sold: ");
                        int quantitySold = scanner.nextInt();

                        inventory.sellProduct(soldProductName, quantitySold);
                        break;

                    case 4: // Display All Products
                        inventory.displayAllProducts();
                        break;

                    case 5: // Display Low Stock Products
                        inventory.displayLowStockProducts();
                        break;

                    case 6: // Exit
                        System.out.println("Exiting... Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Error: Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input. Please try again.");
                scanner.nextLine(); // Consume invalid input
            }
        }
    }
}
