import java.util.Scanner;

class MobileRecharge {
    private String mobileNumber;
    private String operator;
    private double rechargeAmount;
    private int validity;

    MobileRecharge(String mobileNumber, String operator) {
        setMobileNumber(mobileNumber);
        this.operator = operator;
        this.rechargeAmount = 0;
        this.validity = 0;
    }

    public void setMobileNumber(String mobileNumber) {
        if (mobileNumber.matches("[6-9][0-9]{9}")) {
            this.mobileNumber = mobileNumber;
        } else {
            this.mobileNumber = null;
        }
    }

    public void recharge(double amount, int validity) {
        if (mobileNumber == null) {
            System.out.println("Invalid mobile number.");
        } else if (amount <= 0 || validity <= 0) {
            System.out.println("Invalid recharge amount or validity.");
        } else {
            this.rechargeAmount = amount;
            this.validity = validity;

            System.out.println("\nRecharge Successful!");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Operator: " + operator);
            System.out.println("Recharge Amount: Rs. " + rechargeAmount);
            System.out.println("Validity: " + validity + " days");
        }
    }

    public void displayRechargeDetails() {
        System.out.println("\n========== RECHARGE DETAILS ==========");
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Operator: " + operator);
        System.out.println("Recharge Amount: Rs. " + rechargeAmount);
        System.out.println("Validity: " + validity + " days");
    }
}

public class MobileRechargeApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.print("Enter Operator: ");
        String operator = sc.nextLine();

        MobileRecharge recharge = new MobileRecharge(mobile, operator);

        System.out.print("Enter Recharge Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Validity in Days: ");
        int validity = sc.nextInt();

        recharge.recharge(amount, validity);

        sc.close();
    }
}