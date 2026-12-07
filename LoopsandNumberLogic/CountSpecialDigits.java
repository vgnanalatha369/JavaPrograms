
package LoopsandNumberLogic;

import java.util.Scanner;

public class CountSpecialDigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            num = -num;
        }

        int primeCount = 0;
        int evenCount = 0;
        int oddCount = 0;

        if (num == 0) {
            evenCount = 1;
        }

        while (num > 0) {

            int digit = num % 10;

            if (digit == 2 || digit == 3 ||
                digit == 5 || digit == 7) {

                primeCount++;
            }

            if (digit % 2 == 0) {

                evenCount++;

            } else {

                oddCount++;
            }

            num = num / 10;
        }

        System.out.println("Prime Digits: " + primeCount);
        System.out.println("Even Digits: " + evenCount);
        System.out.println("Odd Digits: " + oddCount);

        sc.close();
    }
}
