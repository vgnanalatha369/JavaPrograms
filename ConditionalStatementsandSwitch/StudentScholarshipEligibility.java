
package ConditionalStatementsandSwitch;

import java.util.Scanner;

public class StudentScholarshipEligibility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student marks: ");
        double marks = sc.nextDouble();

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        System.out.print("Enter family annual income: ");
        double income = sc.nextDouble();

        if (marks < 0 || marks > 100 || attendance < 0 ||
            attendance > 100 || income < 0) {

            System.out.println("Invalid input");

        } else if (marks >= 80 && attendance >= 75 && income <= 200000) {

            System.out.println("Student is eligible for scholarship");

        } else {

            System.out.println("Student is not eligible for scholarship");
        }

        sc.close();
    }
}
