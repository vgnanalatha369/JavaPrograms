import java.util.ArrayList;
import java.util.Scanner;

class Person {

    protected int id;
    protected String name;
    protected int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public void displayPersonDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {

    private String specialization;

    Doctor(int id, String name, int age, String specialization) {
        super(id, name, age);
        this.specialization = specialization;
    }

    public String getDoctorName() {
        return name;
    }

    public void displayDoctorDetails() {
        displayPersonDetails();
        System.out.println("Specialization: " + specialization);
    }
}

class Patient extends Person {

    private String disease;

    Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
    }

    public String getPatientName() {
        return name;
    }

    public void displayPatientDetails() {
        displayPersonDetails();
        System.out.println("Disease: " + disease);
    }
}

class Appointment {

    private Doctor doctor;
    private Patient patient;
    private String appointmentDate;
    private String appointmentTime;
    private double consultationFee;

    private static ArrayList<Appointment> appointments = new ArrayList<>();

    Appointment(Doctor doctor, Patient patient, String appointmentDate,
                String appointmentTime, double consultationFee) {

        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.consultationFee = consultationFee;
    }

    public static void bookAppointment(Doctor doctor, Patient patient,
                                       String date, String time, double fee) {

        for (Appointment appointment : appointments) {

            boolean sameDoctor = appointment.doctor.id == doctor.id;
            boolean sameDate = appointment.appointmentDate.equals(date);
            boolean sameTime = appointment.appointmentTime.equals(time);

            if (sameDoctor && sameDate && sameTime) {
                System.out.println("Appointment slot is already booked.");
                return;
            }
        }

        Appointment appointment =
                new Appointment(doctor, patient, date, time, fee);

        appointments.add(appointment);

        System.out.println("Appointment booked successfully.");
    }

    public static void displayAppointments() {

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (Appointment appointment : appointments) {

            System.out.println("\n----- APPOINTMENT DETAILS -----");

            System.out.println("Doctor Name: " +
                    appointment.doctor.getDoctorName());

            System.out.println("Patient Name: " +
                    appointment.patient.getPatientName());

            System.out.println("Appointment Date: " +
                    appointment.appointmentDate);

            System.out.println("Appointment Time: " +
                    appointment.appointmentTime);

            System.out.println("Consultation Fee: Rs." +
                    appointment.consultationFee);
        }
    }
}

public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Doctor doctor1 = new Doctor(
                101, "Dr. Sharma", 40, "Cardiologist");

        Doctor doctor2 = new Doctor(
                102, "Dr. Kumar", 45, "Dermatologist");

        Patient patient1 = new Patient(
                201, "Rahul", 25, "Heart Problem");

        Patient patient2 = new Patient(
                202, "Priya", 30, "Skin Allergy");

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Doctors");
            System.out.println("2. Display Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. Display Appointments");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nDoctor 1:");
                    doctor1.displayDoctorDetails();

                    System.out.println("\nDoctor 2:");
                    doctor2.displayDoctorDetails();
                    break;

                case 2:
                    System.out.println("\nPatient 1:");
                    patient1.displayPatientDetails();

                    System.out.println("\nPatient 2:");
                    patient2.displayPatientDetails();
                    break;

                case 3:
                    System.out.println("\nSelect Doctor:");
                    System.out.println("1. Dr. Sharma");
                    System.out.println("2. Dr. Kumar");

                    int doctorChoice = sc.nextInt();

                    Doctor selectedDoctor;

                    if (doctorChoice == 1) {
                        selectedDoctor = doctor1;
                    } else if (doctorChoice == 2) {
                        selectedDoctor = doctor2;
                    } else {
                        System.out.println("Invalid Doctor Choice.");
                        break;
                    }

                    System.out.println("\nSelect Patient:");
                    System.out.println("1. Rahul");
                    System.out.println("2. Priya");

                    int patientChoice = sc.nextInt();

                    Patient selectedPatient;

                    if (patientChoice == 1) {
                        selectedPatient = patient1;
                    } else if (patientChoice == 2) {
                        selectedPatient = patient2;
                    } else {
                        System.out.println("Invalid Patient Choice.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time (HH:MM): ");
                    String time = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = sc.nextDouble();

                    if (fee < 0) {
                        System.out.println("Invalid Consultation Fee.");
                    } else {
                        Appointment.bookAppointment(
                                selectedDoctor,
                                selectedPatient,
                                date,
                                time,
                                fee
                        );
                    }
                    break;

                case 4:
                    Appointment.displayAppointments();
                    break;

                case 5:
                    System.out.println("Thank you for using Hospital Management System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}