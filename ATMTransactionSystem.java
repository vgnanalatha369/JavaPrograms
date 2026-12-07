

import java.util.Scanner;

class ATM {
    private String accountNumber;
    private int pin;
    private double balance;

    ATM(String accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean verifyPIN(int enteredPIN) {
        return pin == enteredPIN;
    }

    public void withdrawCash(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Please collect your cash.");
            System.out.println("Withdrawal successful.");
        }
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: " + balance);
    }
}

public class ATMTransactionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Set your 4-digit PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        ATM atm = new ATM(accountNumber, pin, balance);

        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Cash Withdrawal");
            System.out.println("2. Balance Enquiry");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1 || choice == 2) {
                System.out.print("Enter your PIN: ");
                int enteredPIN = sc.nextInt();

                if (atm.verifyPIN(enteredPIN)) {
                    System.out.println("PIN Verified Successfully.");

                    switch (choice) {
                        case 1:
                            System.out.print("Enter withdrawal amount: ");
                            double amount = sc.nextDouble();
                            atm.withdrawCash(amount);
                            break;

                        case 2:
                            atm.displayBalance();
                            break;
                    }

                } else {
                    System.out.println("Incorrect PIN. Transaction denied.");
                }
            } else if (choice == 3) {
                System.out.println("Thank you for using ATM.");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}