

import java.util.Scanner;

class Student {
    private int studentId;
    private String name;
    private String department;
    private int mark1;
    private int mark2;
    private int mark3;

    Student(int studentId, String name, String department,
            int mark1, int mark2, int mark3) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    public int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    public double calculatePercentage() {
        return calculateTotal() / 3.0;
    }

    public boolean isPass() {
        return mark1 >= 35 && mark2 >= 35 && mark3 >= 35;
    }

    public void displayDetails() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Subject 1 Marks: " + mark1);
        System.out.println("Subject 2 Marks: " + mark2);
        System.out.println("Subject 3 Marks: " + mark3);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");

        if (isPass()) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}

public class StudentAcademicManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Student " + (i + 1) + " Details");

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Subject 1 Marks: ");
            int mark1 = sc.nextInt();

            System.out.print("Enter Subject 2 Marks: ");
            int mark2 = sc.nextInt();

            System.out.print("Enter Subject 3 Marks: ");
            int mark3 = sc.nextInt();

            sc.nextLine();

            students[i] = new Student(
                id, name, department, mark1, mark2, mark3
            );
        }

        System.out.println("\n========== STUDENT ACADEMIC RESULTS ==========");

        for (int i = 0; i < n; i++) {
            students[i].displayDetails();
            System.out.println("----------------------------------------");
        }

        sc.close();
    }
}