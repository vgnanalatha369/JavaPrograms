
package LoopsandNumberLogic;

import java.util.Scanner;

public class NumberSystemCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive decimal number: ");
        int num = sc.nextInt();

        if (num <= 0) {

            System.out.println("Please enter a positive number");

        } else {

            String binary = "";
            String octal = "";
            String hexadecimal = "";

            int temp = num;

            while (temp > 0) {

                int remainder = temp % 2;
                binary = remainder + binary;
                temp = temp / 2;
            }

            temp = num;

            while (temp > 0) {

                int remainder = temp % 8;
                octal = remainder + octal;
                temp = temp / 8;
            }

            temp = num;

            char[] hexDigits = {
                '0', '1', '2', '3', '4', '5', '6', '7',
                '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
            };

            while (temp > 0) {

                int remainder = temp % 16;
                hexadecimal = hexDigits[remainder] + hexadecimal;
                temp = temp / 16;
            }

            System.out.println("Binary: " + binary);
            System.out.println("Octal: " + octal);
            System.out.println("Hexadecimal: " + hexadecimal);
        }

        sc.close();
    }
}
