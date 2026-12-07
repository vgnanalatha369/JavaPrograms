
import java.util.Scanner;

class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected double rentalPricePerDay;

    Vehicle(String vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rental Price Per Day: " + rentalPricePerDay);
    }
}

class Car extends Vehicle {
    private int seatingCapacity;

    Car(String vehicleNumber, String brand, double rentalPricePerDay,
        int seatingCapacity) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Car Details ---");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

class Bike extends Vehicle {
    private int engineCC;

    Bike(String vehicleNumber, String brand, double rentalPricePerDay,
         int engineCC) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.engineCC = engineCC;
    }

    @Override
    double calculateRental(int days) {
        return rentalPricePerDay * days;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Bike Details ---");
        super.displayDetails();
        System.out.println("Engine CC: " + engineCC);
    }
}

class Bus extends Vehicle {
    private int seatingCapacity;

    Bus(String vehicleNumber, String brand, double rentalPricePerDay,
        int seatingCapacity) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    double calculateRental(int days) {
        return (rentalPricePerDay * days) + 1000;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Bus Details ---");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Bus");
        System.out.print("Choose Vehicle Type: ");
        int choice = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Rental Price Per Day: ");
        double price = sc.nextDouble();

        System.out.print("Enter Number of Rental Days: ");
        int days = sc.nextInt();

        Vehicle vehicle = null;

        switch (choice) {
            case 1:
                System.out.print("Enter Seating Capacity: ");
                int carSeats = sc.nextInt();

                vehicle = new Car(number, brand, price, carSeats);
                break;

            case 2:
                System.out.print("Enter Engine CC: ");
                int engineCC = sc.nextInt();

                vehicle = new Bike(number, brand, price, engineCC);
                break;

            case 3:
                System.out.print("Enter Seating Capacity: ");
                int busSeats = sc.nextInt();

                vehicle = new Bus(number, brand, price, busSeats);
                break;

            default:
                System.out.println("Invalid Vehicle Type");
                sc.close();
                return;
        }

        vehicle.displayDetails();

        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Charges: Rs. "
                + vehicle.calculateRental(days));

        sc.close();
    }
}
