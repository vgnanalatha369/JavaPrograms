
package ConditionalStatementsandSwitch;

import java.util.Scanner;

public class OnlineDeliveryCharge {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter delivery distance in KM: ");
        double distance = sc.nextDouble();

        System.out.print("Are you a member? (yes/no): ");
        String membership = sc.next();

        double deliveryCharge = 0;

        if (amount < 0 || distance < 0) {

            System.out.println("Invalid input");

        } else if (!membership.equalsIgnoreCase("yes") &&
                   !membership.equalsIgnoreCase("no")) {

            System.out.println("Invalid membership status");

        } else {

            if (membership.equalsIgnoreCase("yes")) {

                deliveryCharge = 0;

            } else if (amount >= 1000) {

                deliveryCharge = 0;

            } else if (distance <= 5) {

                deliveryCharge = 40;

            } else if (distance <= 10) {

                deliveryCharge = 70;

            } else {

                deliveryCharge = 100;
            }

            System.out.println("Delivery Charge: Rs. " + deliveryCharge);
            System.out.println("Total Amount: Rs. " + (amount + deliveryCharge));
        }

        sc.close();
    }
}
