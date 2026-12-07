
package LoopsandNumberLogic;

import java.util.Scanner;

public class BinaryEquivalent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive decimal number: ");
        int num = sc.nextInt();

        if (num <= 0) {

            System.out.println("Please enter a positive number");

        } else {

            int temp = num;
            String binary = "";

            while (temp > 0) {

                int remainder = temp % 2;

                binary = remainder + binary;

                temp = temp / 2;
            }

            System.out.println("Binary Equivalent: " + binary);
        }

        sc.close();
    }
}
