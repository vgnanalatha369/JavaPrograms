import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {

    private int itemId;
    private String itemName;
    private double price;

    MenuItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public void displayItem() {
        System.out.println(itemId + ". " + itemName + " - Rs." + price);
    }
}

class Customer {

    private int customerId;
    private String customerName;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
    }
}

class Order {

    private int orderId;
    private Customer customer;
    private ArrayList<MenuItem> orderItems;

    Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        orderItems.add(item);
        System.out.println(item.getItemName() + " added to order.");
    }

    public double calculateTotal() {

        double total = 0;

        for (MenuItem item : orderItems) {
            total += item.getPrice();
        }

        return total;
    }

    public double calculateDiscount() {

        double total = calculateTotal();

        if (total >= 1000) {
            return total * 0.10;
        } else if (total >= 500) {
            return total * 0.05;
        }

        return 0;
    }

    public double calculateFinalBill() {
        return calculateTotal() - calculateDiscount();
    }

    public void displayOrder() {

        System.out.println("\n===== ORDER DETAILS =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getCustomerName());

        System.out.println("\nOrdered Items:");

        for (MenuItem item : orderItems) {
            System.out.println(item.getItemName() +
                    " - Rs." + item.getPrice());
        }

        System.out.println("\nTotal Amount: Rs." + calculateTotal());
        System.out.println("Discount: Rs." + calculateDiscount());
        System.out.println("Final Bill: Rs." + calculateFinalBill());
    }
}

class Restaurant {

    private ArrayList<MenuItem> menuItems = new ArrayList<>();
    private ArrayList<Order> orders = new ArrayList<>();

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void displayMenu() {

        System.out.println("\n===== RESTAURANT MENU =====");

        for (MenuItem item : menuItems) {
            item.displayItem();
        }
    }

    public MenuItem searchMenuItem(int itemId) {

        for (MenuItem item : menuItems) {
            if (item.getItemId() == itemId) {
                return item;
            }
        }

        return null;
    }

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public void displayAllOrders() {

        if (orders.isEmpty()) {
            System.out.println("No orders placed.");
            return;
        }

        for (Order order : orders) {
            order.displayOrder();
        }
    }
}

public class RestaurantOrderManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Restaurant restaurant = new Restaurant();

        restaurant.addMenuItem(new MenuItem(1, "Pizza", 300));
        restaurant.addMenuItem(new MenuItem(2, "Burger", 150));
        restaurant.addMenuItem(new MenuItem(3, "Pasta", 250));
        restaurant.addMenuItem(new MenuItem(4, "Biryani", 400));
        restaurant.addMenuItem(new MenuItem(5, "Ice Cream", 100));

        System.out.print("Enter Customer ID: ");
        int customerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        Customer customer = new Customer(customerId, customerName);

        Order order = new Order(101, customer);

        int choice;

        do {
            System.out.println("\n===== RESTAURANT ORDER MANAGEMENT =====");
            System.out.println("1. Display Menu");
            System.out.println("2. Add Item to Order");
            System.out.println("3. View Current Order");
            System.out.println("4. Place Order");
            System.out.println("5. Display All Orders");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    restaurant.displayMenu();
                    break;

                case 2:
                    restaurant.displayMenu();

                    System.out.print("Enter Item ID: ");
                    int itemId = sc.nextInt();

                    MenuItem item = restaurant.searchMenuItem(itemId);

                    if (item != null) {
                        order.addItem(item);
                    } else {
                        System.out.println("Menu item not found.");
                    }
                    break;

                case 3:
                    order.displayOrder();
                    break;

                case 4:
                    restaurant.placeOrder(order);
                    System.out.println("Order placed successfully.");
                    order.displayOrder();
                    break;

                case 5:
                    restaurant.displayAllOrders();
                    break;

                case 6:
                    System.out.println("Thank you for visiting our restaurant.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}