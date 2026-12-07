
package LoopsandNumberLogic;

import java.util.Scanner;

public class ArithmeticProgression {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term: ");
        int first = sc.nextInt();

        System.out.print("Enter common difference: ");
        int difference = sc.nextInt();

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        if (n <= 0) {

            System.out.println("Invalid number of terms");

        } else {

            int term = first;
            int sum = 0;

            System.out.println("Arithmetic Progression:");

            for (int i = 1; i <= n; i++) {

                System.out.print(term + " ");

                sum = sum + term;

                term = term + difference;
            }

            System.out.println();
            System.out.println("Sum of AP: " + sum);
        }

        sc.close();
    }
}
