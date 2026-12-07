
package LogicandMathematical;

import java.util.Scanner;

public class TrainTicketFareCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter passenger age: ");
        int age = sc.nextInt();

        System.out.print("Enter distance in KM: ");
        double distance = sc.nextDouble();

        System.out.print("Enter class (Sleeper/AC/General): ");
        String travelClass = sc.next();

        double rate = 0;
        double fare;

        if (age < 0 || distance <= 0) {

            System.out.println("Invalid input");

        } else {

            if (travelClass.equalsIgnoreCase("Sleeper")) {
                rate = 1.5;
            } else if (travelClass.equalsIgnoreCase("AC")) {
                rate = 3.0;
            } else if (travelClass.equalsIgnoreCase("General")) {
                rate = 0.5;
            } else {
                System.out.println("Invalid class");
                sc.close();
                return;
            }

            fare = distance * rate;

            if (age < 5) {
                fare = 0;
            } else if (age >= 60) {
                fare = fare * 0.5;
            }

            System.out.println("Ticket Fare: Rs. " + fare);
        }

        sc.close();
    }
}
