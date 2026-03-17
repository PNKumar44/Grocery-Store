package com.balajikirana;

import com.balajikirana.model.OrderItem;
import com.balajikirana.model.Product;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private final List<Product> availableProducts = new ArrayList<>();
    private List<OrderItem> currentBill = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Create an instance of the app and run it
        Main storeApp = new Main();
        storeApp.initializeProducts(); // Load products into the store
        storeApp.run(); // Start the main application loop
    }

    /**
     * Populates the store with some sample products.
     * In a real application, this data would come from a database or a file.
     */
    private void initializeProducts() {
        availableProducts.add(new Product(1, "Parle-G Biscuit", 10.00));
        availableProducts.add(new Product(2, "Good Day Biscuit", 20.00));
        availableProducts.add(new Product(3, "Lays Chips", 20.00));
        availableProducts.add(new Product(4, "Sugar (1kg)", 45.00));
        availableProducts.add(new Product(5, "Milk (1L)", 55.00));
        availableProducts.add(new Product(6, "Rice (1kg)", 60.00));
        availableProducts.add(new Product(7, "Soap", 30.00));
    }

    /**
     * The main loop of the application.
     */
    public void run() {
        System.out.println("==========================================");
        System.out.println(" Welcome to Balaji Kirana General Stores ");
        System.out.println("==========================================");

        while (true) {
            displayMenu();
            System.out.print("Please enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addItemToBill();
                    break;
                case "2":
                    printBill();
                    currentBill = new ArrayList<>(); // Reset for the next customer
                    break;
                case "3":
                    System.out.println("Thank you for using the application. Goodbye!");
                    return; // Exit the application
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add Item to Bill");
        System.out.println("2. Finalize and Print Bill");
        System.out.println("3. Exit");
    }

    private void displayProducts() {
        System.out.println("\n--- Available Products ---");
        System.out.printf("%-5s %-20s %-10s\n", "ID", "Name", "Price");
        System.out.println("----------------------------------------");
        for (Product p : availableProducts) {
            System.out.printf("%-5d %-20s %-10.2f\n", p.id(), p.name(), p.price());
        }
        System.out.println("----------------------------------------");
    }

    private void addItemToBill() {
        displayProducts();
        try {
            System.out.print("Enter the Product ID to add: ");
            int productId = Integer.parseInt(scanner.nextLine());

            Product selectedProduct = null;
            for (Product p : availableProducts) {
                if (p.id() == productId) {
                    selectedProduct = p;
                    break;
                }
            }

            if (selectedProduct == null) {
                System.out.println("Error: Product with this ID not found.");
                return;
            }

            System.out.print("Enter the quantity: ");
            int quantity = Integer.parseInt(scanner.nextLine());

            if (quantity <= 0) {
                System.out.println("Error: Quantity must be positive.");
                return;
            }

            currentBill.add(new OrderItem(selectedProduct, quantity));
            System.out.println("'" + selectedProduct.name() + "' (x" + quantity + ") added to the bill.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input. Please enter a number.");
        }
    }

    private void printBill() {
        if (currentBill.isEmpty()) {
            System.out.println("The bill is empty. Nothing to print.");
            return;
        }

        double totalAmount = 0.0;
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();

        System.out.println("\n\n\n--- FINAL BILL ---");
        System.out.println("******************************************");
        System.out.println("      Balaji Kirana General Stores      ");
        System.out.println("******************************************");
        System.out.println("Date: " + dtf.format(now));
        System.out.println("------------------------------------------");
        System.out.printf("%-20s %-5s %-10s\n", "Item", "Qty", "Subtotal");
        System.out.println("------------------------------------------");

        for (OrderItem item : currentBill) {
            System.out.printf("%-20s %-5d %-10.2f\n",
                item.getProduct().name(),
                item.getQuantity(),
                item.getSubtotal());
            totalAmount += item.getSubtotal();
        }

        System.out.println("------------------------------------------");
        System.out.printf("%-26s %-10.2f\n", "TOTAL AMOUNT:", totalAmount);
        System.out.println("******************************************");
        System.out.println("      Thank You! Please Visit Again!      ");
        System.out.println("******************************************\n\n\n");
    }
}