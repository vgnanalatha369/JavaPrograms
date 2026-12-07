
package LogicandMathematical;

import java.util.Scanner;

public class ATMCashWithdrawal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double minimumBalance = 1000;

        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (balance < minimumBalance) {

            System.out.println("Minimum balance requirement not satisfied");

        } else if (amount <= 0) {

            System.out.println("Invalid withdrawal amount");

        } else if (amount > balance - minimumBalance) {

            System.out.println("Insufficient funds or minimum balance violation");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}
