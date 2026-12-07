
package PatternProgramming;

import java.util.Scanner;

public class AlphabetIncreasingPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        if (n < 1 || n > 26) {

            System.out.println("Enter rows between 1 and 26");

        } else {

            for (int i = 1; i <= n; i++) {

                for (int j = 0; j < i; j++) {

                    char ch = (char) ('A' + j);

                    System.out.print(ch);
                }

                System.out.println();
            }
        }

        sc.close();
    }
}
