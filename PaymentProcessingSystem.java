
import java.util.Scanner;

class Payment {

    protected double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing payment...");
    }
}

class UPIPayment extends Payment {

    private String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- UPI Payment ---");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("UPI Payment Successful!");
    }
}

class CardPayment extends Payment {

    private String cardHolderName;
    private String cardNumber;

    CardPayment(double amount, String cardHolderName, String cardNumber) {
        super(amount);
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Card Payment ---");
        System.out.println("Card Holder: " + cardHolderName);
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Card Payment Successful!");
    }
}

class NetBankingPayment extends Payment {

    private String bankName;
    private String accountHolderName;

    NetBankingPayment(double amount, String bankName,
                      String accountHolderName) {
        super(amount);
        this.bankName = bankName;
        this.accountHolderName = accountHolderName;
    }

    @Override
    void processPayment() {
        System.out.println("\n--- Net Banking Payment ---");
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}

public class PaymentProcessingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Payment Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        Payment payment = null;

        switch (choice) {

            case 1:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();

                payment = new UPIPayment(amount, upiId);
                break;

            case 2:
                System.out.print("Enter Card Holder Name: ");
                String holderName = sc.nextLine();

                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();

                payment = new CardPayment(
                    amount, holderName, cardNumber
                );
                break;

            case 3:
                System.out.print("Enter Bank Name: ");
                String bankName = sc.nextLine();

                System.out.print("Enter Account Holder Name: ");
                String accountName = sc.nextLine();

                payment = new NetBankingPayment(
                    amount, bankName, accountName
                );
                break;

            default:
                System.out.println("Invalid Payment Method");
                sc.close();
                return;
        }

        payment.processPayment();

        sc.close();
    }
}
