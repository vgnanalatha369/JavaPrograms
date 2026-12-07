
import java.util.Scanner;

interface PaymentGateway {

    void makePayment();

    void refundPayment();
}

class UPI implements PaymentGateway {

    private String upiId;
    private double amount;

    UPI(String upiId, double amount) {
        this.upiId = upiId;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("UPI Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("Refund of Rs. " + amount + " processed to UPI.");
    }
}

class CreditCard implements PaymentGateway {

    private String cardHolderName;
    private String cardNumber;
    private double amount;

    CreditCard(String cardHolderName, String cardNumber, double amount) {
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("\n--- Credit Card Payment ---");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Credit Card Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("Refund of Rs. " + amount + " processed to Credit Card.");
    }
}

class DebitCard implements PaymentGateway {

    private String cardHolderName;
    private String cardNumber;
    private double amount;

    DebitCard(String cardHolderName, String cardNumber, double amount) {
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.amount = amount;
    }

    @Override
    public void makePayment() {
        System.out.println("\n--- Debit Card Payment ---");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Payment Amount: Rs. " + amount);
        System.out.println("Debit Card Payment Successful!");
    }

    @Override
    public void refundPayment() {
        System.out.println("Refund of Rs. " + amount + " processed to Debit Card.");
    }
}

public class OnlineShoppingPaymentGateway {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        PaymentGateway payment;

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();

                payment = new UPI(upiId, amount);
                break;

            case 2:
                System.out.print("Enter Card Holder Name: ");
                String creditName = sc.nextLine();

                System.out.print("Enter Card Number: ");
                String creditNumber = sc.nextLine();

                payment = new CreditCard(creditName, creditNumber, amount);
                break;

            case 3:
                System.out.print("Enter Card Holder Name: ");
                String debitName = sc.nextLine();

                System.out.print("Enter Card Number: ");
                String debitNumber = sc.nextLine();

                payment = new DebitCard(debitName, debitNumber, amount);
                break;

            default:
                System.out.println("Invalid Payment Method");
                sc.close();
                return;
        }

        payment.makePayment();

        System.out.print("\nDo you want a refund? (yes/no): ");
        String choiceRefund = sc.nextLine();

        if (choiceRefund.equalsIgnoreCase("yes")) {
            payment.refundPayment();
        }

        sc.close();
    }
}
