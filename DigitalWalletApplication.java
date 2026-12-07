import java.util.Scanner;

class DigitalWallet {
    private int userId;
    private String username;
    private double walletBalance;

    DigitalWallet(int userId, String username, double walletBalance) {
        this.userId = userId;
        this.username = username;

        if (walletBalance >= 0) {
            this.walletBalance = walletBalance;
        } else {
            this.walletBalance = 0;
        }
    }

    public void addMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Enter a positive amount.");
        } else {
            walletBalance += amount;
            System.out.println("Money added successfully.");
            System.out.println("Added Amount: Rs. " + amount);
            System.out.println("Updated Balance: Rs. " + walletBalance);
        }
    }

    public void makePayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
        } else if (amount > walletBalance) {
            System.out.println("Payment failed. Insufficient wallet balance.");
        } else {
            walletBalance -= amount;
            System.out.println("Payment successful.");
            System.out.println("Paid Amount: Rs. " + amount);
            System.out.println("Remaining Balance: Rs. " + walletBalance);
        }
    }

    public void displayWalletDetails() {
        System.out.println("\n========== WALLET DETAILS ==========");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Wallet Balance: Rs. " + walletBalance);
        System.out.println("====================================");
    }
}

public class DigitalWalletApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Wallet Balance: ");
        double balance = sc.nextDouble();

        DigitalWallet wallet = new DigitalWallet(id, name, balance);

        int choice;

        do {
            System.out.println("\n1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. Display Wallet Details");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to add: ");
                    double addAmount = sc.nextDouble();
                    wallet.addMoney(addAmount);
                    break;

                case 2:
                    System.out.print("Enter payment amount: ");
                    double paymentAmount = sc.nextDouble();
                    wallet.makePayment(paymentAmount);
                    break;

                case 3:
                    wallet.displayWalletDetails();
                    break;

                case 4:
                    System.out.println("Thank you for using Digital Wallet.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}