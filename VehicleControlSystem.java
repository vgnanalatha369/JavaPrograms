
interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car starts using the ignition key.");
    }

    @Override
    public void stop() {
        System.out.println("Car stops using the brake pedal.");
    }

    @Override
    public void accelerate() {
        System.out.println("Car accelerates using the accelerator pedal.");
    }
}

class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike starts using the self-start button.");
    }

    @Override
    public void stop() {
        System.out.println("Bike stops using the hand brake.");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike accelerates using the throttle.");
    }
}

class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric Scooter starts using the power button.");
    }

    @Override
    public void stop() {
        System.out.println("Electric Scooter stops using the electronic brake.");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric Scooter accelerates using the throttle.");
    }
}

public class VehicleControlSystem {

    public static void main(String[] args) {

        VehicleControl car = new Car();
        VehicleControl bike = new Bike();
        VehicleControl scooter = new ElectricScooter();

        System.out.println("--- Car Controls ---");
        car.start();
        car.accelerate();
        car.stop();

        System.out.println("\n--- Bike Controls ---");
        bike.start();
        bike.accelerate();
        bike.stop();

        System.out.println("\n--- Electric Scooter Controls ---");
        scooter.start();
        scooter.accelerate();
        scooter.stop();
    }
}
