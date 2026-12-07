
package ConditionalStatementsandSwitch;

import java.util.Scanner;

public class VehicleInsurancePremium {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vehicle type (Car/Bike/Truck): ");
        String type = sc.next();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity in CC: ");
        int capacity = sc.nextInt();

        double premium = 0;

        if (age < 0 || capacity <= 0) {

            System.out.println("Invalid input");

        } else {

            switch (type.toLowerCase()) {

                case "car":
                    premium = 5000;
                    break;

                case "bike":
                    premium = 2000;
                    break;

                case "truck":
                    premium = 10000;
                    break;

                default:
                    System.out.println("Invalid vehicle type");
                    sc.close();
                    return;
            }

            if (age > 10) {
                premium = premium + (premium * 0.30);
            } else if (age > 5) {
                premium = premium + (premium * 0.15);
            }

            if (capacity > 1500) {
                premium = premium + 2000;
            } else if (capacity > 500) {
                premium = premium + 1000;
            }

            System.out.println("Insurance Premium: Rs. " + premium);
        }

        sc.close();
    }
}
