
import java.util.Scanner;

abstract class Attendance {

    protected int employeeId;
    protected String employeeName;

    Attendance(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    private double checkInTime;
    private double checkOutTime;

    OfficeAttendance(int employeeId, String employeeName,
                     double checkInTime, double checkOutTime) {
        super(employeeId, employeeName);
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }

    @Override
    double calculateWorkingHours() {
        return checkOutTime - checkInTime;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Office Attendance Report ---");
        super.displayAttendance();
    }
}

class RemoteAttendance extends Attendance {

    private double morningSessionHours;
    private double eveningSessionHours;

    RemoteAttendance(int employeeId, String employeeName,
                     double morningSessionHours, double eveningSessionHours) {
        super(employeeId, employeeName);
        this.morningSessionHours = morningSessionHours;
        this.eveningSessionHours = eveningSessionHours;
    }

    @Override
    double calculateWorkingHours() {
        return morningSessionHours + eveningSessionHours;
    }

    @Override
    void displayAttendance() {
        System.out.println("\n--- Remote Attendance Report ---");
        super.displayAttendance();
    }
}

public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Office Attendance");
        System.out.println("2. Remote Attendance");

        System.out.print("Choose Attendance Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        Attendance attendance;

        switch (choice) {

            case 1:
                System.out.print("Enter Check-In Time (e.g. 9.0): ");
                double checkIn = sc.nextDouble();

                System.out.print("Enter Check-Out Time (e.g. 17.0): ");
                double checkOut = sc.nextDouble();

                attendance = new OfficeAttendance(
                    id, name, checkIn, checkOut
                );
                break;

            case 2:
                System.out.print("Enter Morning Session Hours: ");
                double morning = sc.nextDouble();

                System.out.print("Enter Evening Session Hours: ");
                double evening = sc.nextDouble();

                attendance = new RemoteAttendance(
                    id, name, morning, evening
                );
                break;

            default:
                System.out.println("Invalid Attendance Type");
                sc.close();
                return;
        }

        attendance.displayAttendance();

        sc.close();
    }
}
