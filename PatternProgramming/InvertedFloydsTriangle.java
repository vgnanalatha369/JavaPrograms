
package PatternProgramming;

import java.util.Scanner;

public class InvertedFloydsTriangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        if (n <= 0) {

            System.out.println("Enter a positive number of rows");

        } else {

            int total = n * (n + 1) / 2;
            int num = 1;

            for (int i = 1; i <= n; i++) {

                num = 1;

                for (int j = 1; j <= n - i + 1; j++) {
                    num++;
                }

                num = total - (i - 1) * i / 2 - (n - i + 1) + 1;

                for (int j = 1; j <= n - i + 1; j++) {

                    System.out.print(num + " ");
                    num++;
                }

                System.out.println();
            }
        }

        sc.close();
    }
}
