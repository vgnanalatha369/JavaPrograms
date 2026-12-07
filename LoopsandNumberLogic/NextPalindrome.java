
package LoopsandNumberLogic;

import java.util.Scanner;

public class NextPalindrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {

            System.out.println("Enter a positive number");

        } else {

            long next = (long) num + 1;

            while (true) {

                long temp = next;
                long reverse = 0;

                while (temp > 0) {

                    long digit = temp % 10;

                    reverse = reverse * 10 + digit;

                    temp = temp / 10;
                }

                if (next == reverse) {
                    System.out.println("Next Palindrome: " + next);
                    break;
                }

                next++;
            }
        }

        sc.close();
    }
}
