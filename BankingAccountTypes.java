
import java.util.Scanner;

class Account {
    protected String accountNumber;
    protected String holderName;
    protected double balance;

    Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    double calculateAmount() {
        return balance;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs. " + balance);
    }
}

class SavingsAccount extends Account {
    private double interestRate = 4.0;

    SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateAmount() {
        return balance + (balance * interestRate / 100);
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Savings Account ---");
        super.displayDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Balance with Interest: Rs. " + calculateAmount());
    }
}

class CurrentAccount extends Account {
    private double serviceCharge = 500;

    CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    double calculateAmount() {
        return balance - serviceCharge;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Current Account ---");
        super.displayDetails();
        System.out.println("Service Charge: Rs. " + serviceCharge);
        System.out.println("Balance After Charge: Rs. " + calculateAmount());
    }
}

class FixedDepositAccount extends Account {
    private double interestRate = 7.0;
    private int years;

    FixedDepositAccount(String accountNumber, String holderName,
                        double balance, int years) {
        super(accountNumber, holderName, balance);
        this.years = years;
    }

    @Override
    double calculateAmount() {
        return balance + (balance * interestRate * years / 100);
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Fixed Deposit Account ---");
        super.displayDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Deposit Period: " + years + " years");
        System.out.println("Maturity Amount: Rs. " + calculateAmount());
    }
}

public class BankingAccountTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.println("3. Fixed Deposit Account");
        System.out.print("Choose Account Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        Account account = null;

        switch (choice) {
            case 1:
                account = new SavingsAccount(number, name, balance);
                break;

            case 2:
                account = new CurrentAccount(number, name, balance);
                break;

            case 3:
                System.out.print("Enter Deposit Period in Years: ");
                int years = sc.nextInt();

                account = new FixedDepositAccount(
                    number, name, balance, years
                );
                break;

            default:
                System.out.println("Invalid Account Type");
                sc.close();
                return;
        }

        account.displayDetails();

        sc.close();
    }
}
