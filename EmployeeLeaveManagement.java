import java.util.Scanner;

abstract class LeaveManagement {

    protected int leaveTaken;

    LeaveManagement(int leaveTaken) {
        this.leaveTaken = leaveTaken;
    }

    abstract int calculateLeaveBalance();

    void displayLeaveDetails() {
        System.out.println("Leave Taken: " + leaveTaken);
        System.out.println("Remaining Leave Balance: " + calculateLeaveBalance());
    }
}

class PermanentEmployee extends LeaveManagement {

    PermanentEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 24 - leaveTaken;
    }
}

class ContractEmployee extends LeaveManagement {

    ContractEmployee(int leaveTaken) {
        super(leaveTaken);
    }

    @Override
    int calculateLeaveBalance() {
        return 12 - leaveTaken;
    }
}

public class EmployeeLeaveManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Permanent Employee");
        System.out.println("2. Contract Employee");
        System.out.print("Enter Employee Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Leave Taken: ");
        int leaveTaken = sc.nextInt();

        LeaveManagement employee;

        if (choice == 1) {
            employee = new PermanentEmployee(leaveTaken);
        } else if (choice == 2) {
            employee = new ContractEmployee(leaveTaken);
        } else {
            System.out.println("Invalid Employee Type");
            sc.close();
            return;
        }

        int balance = employee.calculateLeaveBalance();

        if (leaveTaken < 0 || balance < 0) {
            System.out.println("Invalid Leave Taken");
        } else {
            employee.displayLeaveDetails();
        }

        sc.close();
    }
}