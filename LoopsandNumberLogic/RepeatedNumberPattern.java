
package LoopsandNumberLogic;

import java.util.Scanner;

public class RepeatedNumberPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num <= 0) {

            System.out.println("Enter a positive number");

        } else {

            String str = String.valueOf(num);

            for (int i = 0; i < str.length(); i++) {

                for (int j = 0; j <= i; j++) {

                    System.out.print(str.charAt(i));
                }

                System.out.print(" ");
            }
        }

        sc.close();
    }
}
