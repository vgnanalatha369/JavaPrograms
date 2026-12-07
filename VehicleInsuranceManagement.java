import java.util.Scanner;

abstract class Insurance {

    private int policyId;
    private String policyHolderName;
    private double insuredAmount;

    Insurance(int policyId, String policyHolderName, double insuredAmount) {
        this.policyId = policyId;
        this.policyHolderName = policyHolderName;
        this.insuredAmount = insuredAmount;
    }

    public int getPolicyId() {
        return policyId;
    }

    public String getPolicyHolderName() {
        return policyHolderName;
    }

    public double getInsuredAmount() {
        return insuredAmount;
    }

    abstract double calculatePremium();

    public void displayInsuranceDetails() {
        System.out.println("\n----- INSURANCE PREMIUM REPORT -----");
        System.out.println("Policy ID: " + policyId);
        System.out.println("Policy Holder: " + policyHolderName);
        System.out.println("Insured Amount: Rs." + insuredAmount);
        System.out.println("Premium Amount: Rs." + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    private int carAge;

    CarInsurance(int policyId, String name, double amount, int carAge) {
        super(policyId, name, amount);
        this.carAge = carAge;
    }

    @Override
    double calculatePremium() {
        double rate = 0.05;

        if (carAge > 5) {
            rate = 0.07;
        }

        return getInsuredAmount() * rate;
    }
}

class BikeInsurance extends Insurance {

    private int engineCC;

    BikeInsurance(int policyId, String name, double amount, int engineCC) {
        super(policyId, name, amount);
        this.engineCC = engineCC;
    }

    @Override
    double calculatePremium() {
        double rate;

        if (engineCC <= 150) {
            rate = 0.02;
        } else {
            rate = 0.04;
        }

        return getInsuredAmount() * rate;
    }
}

class HealthInsurance extends Insurance {

    private int age;

    HealthInsurance(int policyId, String name, double amount, int age) {
        super(policyId, name, amount);
        this.age = age;
    }

    @Override
    double calculatePremium() {
        double rate;

        if (age <= 30) {
            rate = 0.03;
        } else if (age <= 50) {
            rate = 0.05;
        } else {
            rate = 0.08;
        }

        return getInsuredAmount() * rate;
    }
}

public class VehicleInsuranceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== INSURANCE MANAGEMENT SYSTEM =====");
        System.out.println("1. Car Insurance");
        System.out.println("2. Bike Insurance");
        System.out.println("3. Health Insurance");

        System.out.print("Enter Insurance Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Policy ID: ");
        int policyId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Policy Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Insured Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid insured amount.");
            sc.close();
            return;
        }

        Insurance insurance;

        switch (choice) {

            case 1:
                System.out.print("Enter Car Age: ");
                int carAge = sc.nextInt();

                if (carAge < 0) {
                    System.out.println("Invalid car age.");
                    break;
                }

                insurance = new CarInsurance(
                        policyId, name, amount, carAge);
                insurance.displayInsuranceDetails();
                break;

            case 2:
                System.out.print("Enter Bike Engine CC: ");
                int engineCC = sc.nextInt();

                if (engineCC <= 0) {
                    System.out.println("Invalid engine CC.");
                    break;
                }

                insurance = new BikeInsurance(
                        policyId, name, amount, engineCC);
                insurance.displayInsuranceDetails();
                break;

            case 3:
                System.out.print("Enter Policy Holder Age: ");
                int age = sc.nextInt();

                if (age <= 0) {
                    System.out.println("Invalid age.");
                    break;
                }

                insurance = new HealthInsurance(
                        policyId, name, amount, age);
                insurance.displayInsuranceDetails();
                break;

            default:
                System.out.println("Invalid Insurance Type.");
        }

        sc.close();
    }
}