package task;
import java.util.Scanner;
public class Calculator {
    // Basic Arithmetic
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Cannot divide by zero.");
            return 0;
        }
        return a / b;
    }

    // Scientific
    public static double squareRoot(double a) {
        if (a < 0) {
            System.out.println("Error: Negative number.");
            return 0;
        }
        return Math.sqrt(a);
    }

    public static double power(double base, double exp) {
        return Math.pow(base, exp);
    }

    // Temperature Conversion
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    // Currency Conversion (Example rate)
    public static double usdToInr(double usd) {
        return usd * 83;
    }

    public static double inrToUsd(double inr) {
        return inr / 83;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Enhanced Console Calculator =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Celsius to Fahrenheit");
            System.out.println("8. Fahrenheit to Celsius");
            System.out.println("9. USD to INR");
            System.out.println("10. INR to USD");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            double num1, num2, result;

            switch (choice) {

                case 1:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + add(num1, num2));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + subtract(num1, num2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + multiply(num1, num2));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + divide(num1, num2));
                    break;

                case 5:
                    System.out.print("Enter number: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + squareRoot(num1));
                    break;

                case 6:
                    System.out.print("Enter base: ");
                    num1 = sc.nextDouble();
                    System.out.print("Enter exponent: ");
                    num2 = sc.nextDouble();
                    System.out.println("Result: " + power(num1, num2));
                    break;

                case 7:
                    System.out.print("Enter Celsius: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + celsiusToFahrenheit(num1) + " °F");
                    break;

                case 8:
                    System.out.print("Enter Fahrenheit: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: " + fahrenheitToCelsius(num1) + " °C");
                    break;

                case 9:
                    System.out.print("Enter USD: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: ₹" + usdToInr(num1));
                    break;

                case 10:
                    System.out.print("Enter INR: ");
                    num1 = sc.nextDouble();
                    System.out.println("Result: $" + inrToUsd(num1));
                    break;

                case 0:
                    System.out.println("Thank you! Calculator closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}

