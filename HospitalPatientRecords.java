package OOPSPrograms;

import java.util.Scanner;

class Patient {
    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    Patient(int patientId, String name, int age, String disease, double consultationFee) {
        this.patientId = patientId;
        this.name = name;
        setAge(age);
        this.disease = disease;
        setConsultationFee(consultationFee);
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be between 1 and 120.");
            this.age = 0;
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee >= 0) {
            this.consultationFee = consultationFee;
        } else {
            System.out.println("Invalid consultation fee.");
            this.consultationFee = 0;
        }
    }

    public void displayPatientInformation() {
        System.out.println("\n========== PATIENT DETAILS ==========");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("=====================================");
    }
}

public class HospitalPatientRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = sc.nextDouble();

        Patient patient = new Patient(id, name, age, disease, fee);

        patient.displayPatientInformation();

        sc.close();
    }
}