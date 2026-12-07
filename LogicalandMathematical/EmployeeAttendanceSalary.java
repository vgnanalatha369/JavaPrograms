
package LogicandMathematical;

import java.util.Scanner;

public class EmployeeAttendanceSalary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter total working days: ");
        int workingDays = sc.nextInt();

        System.out.print("Enter attended days: ");
        int attendedDays = sc.nextInt();

        if (salary < 0 || workingDays <= 0 ||
            attendedDays < 0 || attendedDays > workingDays) {

            System.out.println("Invalid input");

        } else {

            double perDaySalary = salary / workingDays;

            double payableSalary = perDaySalary * attendedDays;

            System.out.println("Per Day Salary: " + perDaySalary);
            System.out.println("Payable Salary: " + payableSalary);
        }

        sc.close();
    }
}
