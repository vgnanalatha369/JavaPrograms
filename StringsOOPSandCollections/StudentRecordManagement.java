package StringsOOPSandCollections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {
    int studentId;
    String studentName;
    String department;

    Student(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> studentMap = new HashMap<>();

        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (studentMap.containsKey(id)) {
                        System.out.println("Student ID already exists.");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Student s = new Student(id, name, department);

                    students.add(s);
                    studentMap.put(id, s);

                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    if (studentMap.containsKey(searchId)) {
                        studentMap.get(searchId).displayStudent();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    if (studentMap.containsKey(updateId)) {
                        System.out.print("Enter New Student Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String newDepartment = sc.nextLine();

                        Student oldStudent = studentMap.get(updateId);

                        oldStudent.studentName = newName;
                        oldStudent.department = newDepartment;

                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();

                    if (studentMap.containsKey(deleteId)) {
                        Student deletedStudent = studentMap.remove(deleteId);
                        students.remove(deletedStudent);

                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No student records available.");
                    } else {
                        for (Student student : students) {
                            student.displayStudent();
                            System.out.println("------------------");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Student Management.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}