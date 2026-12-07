
import java.util.Scanner;

class Course {
    protected int courseId;
    protected String courseName;
    protected double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    double calculateFinalFee() {
        return courseFee;
    }

    void displayDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: Rs. " + courseFee);
    }
}

class OnlineCourse extends Course {
    private String platformName;
    private int duration;

    OnlineCourse(int courseId, String courseName, double courseFee,
                 String platformName, int duration) {
        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Online Course Details ---");
        super.displayDetails();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " months");
    }
}

class OfflineCourse extends Course {
    private String classroomLocation;
    private String batchTiming;

    OfflineCourse(int courseId, String courseName, double courseFee,
                  String classroomLocation, String batchTiming) {
        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + 1500;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Offline Course Details ---");
        super.displayDetails();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
    }
}

public class OnlineCourseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Online Course");
        System.out.println("2. Offline Course");
        System.out.print("Choose Course Type: ");
        int choice = sc.nextInt();

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();

        Course course = null;

        switch (choice) {
            case 1:
                System.out.print("Enter Platform Name: ");
                String platform = sc.nextLine();

                System.out.print("Enter Duration (months): ");
                int duration = sc.nextInt();

                course = new OnlineCourse(
                    id, name, fee, platform, duration
                );
                break;

            case 2:
                System.out.print("Enter Classroom Location: ");
                String location = sc.nextLine();

                System.out.print("Enter Batch Timing: ");
                String timing = sc.nextLine();

                course = new OfflineCourse(
                    id, name, fee, location, timing
                );
                break;

            default:
                System.out.println("Invalid Course Type");
                sc.close();
                return;
        }

        course.displayDetails();

        System.out.println("Final Course Fee: Rs. "
                + course.calculateFinalFee());

        sc.close();
    }
}
