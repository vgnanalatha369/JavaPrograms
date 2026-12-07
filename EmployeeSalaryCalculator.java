

import java.util.Scanner;

class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;
    private String department;

    Employee(int employeeId, String name, double basicSalary, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        this.department = department;
    }

    public double calculateHRA() {
        return basicSalary * 0.20;
    }

    public double calculateDA() {
        return basicSalary * 0.10;
    }

    public double calculateGrossSalary() {
        return basicSalary + calculateHRA() + calculateDA();
    }

    public double calculatePF() {
        return basicSalary * 0.12;
    }

    public double calculateDeductions() {
        return calculatePF() + 200;
    }

    public double calculateNetSalary() {
        return calculateGrossSalary() - calculateDeductions();
    }

    public void displaySalaryReport() {
        System.out.println("\n========== EMPLOYEE SALARY REPORT ==========");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + calculateHRA());
        System.out.println("DA: " + calculateDA());
        System.out.println("Gross Salary: " + calculateGrossSalary());
        System.out.println("PF Deduction: " + calculatePF());
        System.out.println("Professional Tax: 200");
        System.out.println("Total Deductions: " + calculateDeductions());
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}

public class EmployeeSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Employee " + (i + 1) + " Details");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Basic Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            employees[i] = new Employee(id, name, salary, department);
        }

        for (int i = 0; i < n; i++) {
            employees[i].displaySalaryReport();
        }

        sc.close();
    }
}