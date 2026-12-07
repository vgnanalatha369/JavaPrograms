package StringsOOPSandCollections;

import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        int atPosition = email.indexOf('@');
        int dotPosition = email.lastIndexOf('.');

        if (email.contains(" ")) {
            System.out.println("Invalid Email Address");
        } else if (atPosition <= 0) {
            System.out.println("Invalid Email Address");
        } else if (atPosition != email.lastIndexOf('@')) {
            System.out.println("Invalid Email Address");
        } else if (dotPosition <= atPosition + 1) {
            System.out.println("Invalid Email Address");
        } else if (dotPosition == email.length() - 1) {
            System.out.println("Invalid Email Address");
        } else if (dotPosition - atPosition <= 1) {
            System.out.println("Invalid Email Address");
        } else if (email.substring(dotPosition + 1).length() < 2) {
            System.out.println("Invalid Email Address");
        } else {
            System.out.println("Valid Email Address");
        }

        sc.close();
    }
}