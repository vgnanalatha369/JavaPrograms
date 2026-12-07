
class Calculator {

    // Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Add two double values
    double add(double a, double b) {
        return a + b;
    }

    // Add two numbers with different data types
    double add(int a, double b) {
        return a + b;
    }

    // Multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // Multiply three integers
    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Multiply two double values
    double multiply(double a, double b) {
        return a * b;
    }

    // Multiply two numbers with different data types
    double multiply(int a, double b) {
        return a * b;
    }
}

public class CalculatorApplication {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println("----- ADDITION -----");

        System.out.println("Two Integers: " + calculator.add(10, 20));

        System.out.println("Three Integers: " + calculator.add(10, 20, 30));

        System.out.println("Two Doubles: " + calculator.add(10.5, 20.5));

        System.out.println("Different Data Types: " + calculator.add(10, 20.5));

        System.out.println("\n----- MULTIPLICATION -----");

        System.out.println("Two Integers: " + calculator.multiply(5, 4));

        System.out.println("Three Integers: " + calculator.multiply(2, 3, 4));

        System.out.println("Two Doubles: " + calculator.multiply(2.5, 4.0));

        System.out.println("Different Data Types: " + calculator.multiply(5, 2.5));
    }
}
