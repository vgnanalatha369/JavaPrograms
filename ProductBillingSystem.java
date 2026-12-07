package OOPSPrograms;

import java.util.Scanner;

class Product {
    private int productId;
    private String name;
    private double price;
    private int quantity;

    Product(int productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotalPrice() {
        return price * quantity;
    }

    public double calculateDiscount() {
        if (quantity >= 10) {
            return calculateTotalPrice() * 0.10;
        } else if (quantity >= 5) {
            return calculateTotalPrice() * 0.05;
        } else {
            return 0;
        }
    }

    public double calculateFinalAmount() {
        return calculateTotalPrice() - calculateDiscount();
    }

    public void generateBill() {
        System.out.println("\n========== PRODUCT BILL ==========");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price per Item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + calculateTotalPrice());
        System.out.println("Discount: " + calculateDiscount());
        System.out.println("Final Amount: " + calculateFinalAmount());
        System.out.println("==================================");
    }
}

public class ProductBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Product " + (i + 1) + " Details");

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            products[i] = new Product(id, name, price, quantity);
        }

        for (int i = 0; i < n; i++) {
            products[i].generateBill();
        }

        sc.close();
    }
}
