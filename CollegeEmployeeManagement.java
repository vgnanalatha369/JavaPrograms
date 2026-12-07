import java.util.Scanner;

class Employee {
    protected int employeeId;
    protected String name;
    protected String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    private String subject;
    private int teachingHours;

    TeachingStaff(int employeeId, String name, String department,
                  String subject, int teachingHours) {
        super(employeeId, name, department);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    public double calculateSalary() {
        return teachingHours * 500;
    }

    public void displayTeachingDetails() {
        System.out.println("\n========== TEACHING STAFF DETAILS ==========");
        displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: Rs. " + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {
    private String jobRole;
    private int workingHours;

    NonTeachingStaff(int employeeId, String name, String department,
                     String jobRole, int workingHours) {
        super(employeeId, name, department);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    public double calculateSalary() {
        return workingHours * 300;
    }

    public void displayNonTeachingDetails() {
        System.out.println("\n========== NON-TEACHING STAFF DETAILS ==========");
        displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: Rs. " + calculateSalary());
    }
}

public class CollegeEmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Teaching Staff");
        System.out.println("2. Non-Teaching Staff");

        System.out.print("Enter employee type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        if (choice == 1) {
            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Teaching Hours: ");
            int hours = sc.nextInt();

            TeachingStaff teacher = new TeachingStaff(
                id, name, department, subject, hours
            );

            teacher.displayTeachingDetails();

        } else if (choice == 2) {
            System.out.print("Enter Job Role: ");
            String role = sc.nextLine();

            System.out.print("Enter Working Hours: ");
            int hours = sc.nextInt();

            NonTeachingStaff staff = new NonTeachingStaff(
                id, name, department, role, hours
            );

            staff.displayNonTeachingDetails();

        } else {
            System.out.println("Invalid employee type.");
        }

        sc.close();
    }
}