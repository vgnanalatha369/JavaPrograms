
package ConditionalStatementsandSwitch;

import java.util.Scanner;

public class CinemaTicketBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter movie type (2D/3D): ");
        String movieType = sc.next();

        System.out.print("Enter seat category (Silver/Gold/Platinum): ");
        String seatCategory = sc.next();

        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        int price = 0;

        if (tickets <= 0) {

            System.out.println("Invalid number of tickets");

        } else {

            switch (seatCategory.toLowerCase()) {

                case "silver":
                    price = 150;
                    break;

                case "gold":
                    price = 250;
                    break;

                case "platinum":
                    price = 350;
                    break;

                default:
                    System.out.println("Invalid seat category");
                    sc.close();
                    return;
            }

            if (movieType.equalsIgnoreCase("3D")) {

                price = price + 100;

            } else if (!movieType.equalsIgnoreCase("2D")) {

                System.out.println("Invalid movie type");
                sc.close();
                return;
            }

            int total = price * tickets;

            System.out.println("Price per ticket: Rs. " + price);
            System.out.println("Number of tickets: " + tickets);
            System.out.println("Total Ticket Cost: Rs. " + total);
        }

        sc.close();
    }
}
