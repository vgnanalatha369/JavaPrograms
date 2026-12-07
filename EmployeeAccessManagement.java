import java.util.Scanner;

class EmployeeAccount {
    private int employeeId;
    private String username;
    private String password;
    private String accessLevel;

    EmployeeAccount(int employeeId, String username, String password, String accessLevel) {
        this.employeeId = employeeId;
        this.username = username;
        this.password = password;
        this.accessLevel = accessLevel;
    }

    public boolean updatePassword(String oldPassword, String newPassword) {
        if (password.equals(oldPassword)) {
            if (newPassword.length() >= 6) {
                password = newPassword;
                System.out.println("Password updated successfully.");
                return true;
            } else {
                System.out.println("New password must contain at least 6 characters.");
                return false;
            }
        } else {
            System.out.println("Incorrect old password.");
            return false;
        }
    }

    public void displayEmployeeDetails() {
        System.out.println("\n========== EMPLOYEE DETAILS ==========");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Username: " + username);
        System.out.println("Access Level: " + accessLevel);
        System.out.println("Password: ********");
    }
}

public class EmployeeAccessManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Access Level: ");
        String accessLevel = sc.nextLine();

        EmployeeAccount employee = new EmployeeAccount(
            id, username, password, accessLevel
        );

        int choice;

        do {
            System.out.println("\n1. Display Employee Details");
            System.out.println("2. Update Password");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    employee.displayEmployeeDetails();
                    break;

                case 2:
                    System.out.print("Enter Old Password: ");
                    String oldPassword = sc.nextLine();

                    System.out.print("Enter New Password: ");
                    String newPassword = sc.nextLine();

                    employee.updatePassword(oldPassword, newPassword);
                    break;

                case 3:
                    System.out.println("Exiting Employee Access Management.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}