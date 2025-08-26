import java.util.InputMismatchException;
import java.util.Scanner;

public class JavaBasics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("\nSelect an operation:");
                System.out.println("1. Print 'Hello, World!'");
                System.out.println("2. Swap two numbers without a temporary variable");
                System.out.println("3. Convert Celsius to Fahrenheit");
                System.out.println("4. Find the largest of three numbers");
                System.out.println("5. Print ASCII value of a character");
                System.out.println("6. Exit");
                System.out.print("Enter your choice (1-6): ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        // Print Hello World
                        System.out.println("Hello, World!");
                        break;

                    case 2:
                        // Swap two numbers without a temporary variable
                        System.out.print("Enter first number: ");
                        int a = scanner.nextInt();
                        System.out.print("Enter second number: ");
                        int b = scanner.nextInt();

                        System.out.println("Before swap: a = " + a + ", b = " + b);
                        a = a + b;
                        b = a - b;
                        a = a - b;
                        System.out.println("After swap: a = " + a + ", b = " + b);
                        break;

                    case 3:
                        // Celsius to Fahrenheit
                        System.out.print("Enter temperature in Celsius: ");
                        double celsius = scanner.nextDouble();
                        double fahrenheit = (celsius * 9/5) + 32;
                        System.out.println(celsius + "°C = " + fahrenheit + "°F");
                        break;

                    case 4:
                        // Find largest of three numbers
                        System.out.print("Enter first number: ");
                        int num1 = scanner.nextInt();
                        System.out.print("Enter second number: ");
                        int num2 = scanner.nextInt();
                        System.out.print("Enter third number: ");
                        int num3 = scanner.nextInt();

                        int largest = num1;
                        if (num2 > largest) {
                            largest = num2;
                        }
                        if (num3 > largest) {
                            largest = num3;
                        }
                        System.out.println("The largest number is: " + largest);
                        break;

                    case 5:
                        // ASCII value of a character
                        System.out.print("Enter a character: ");
                        char ch = scanner.next().charAt(0);
                        int asciiValue = (int) ch;
                        System.out.println("ASCII value of '" + ch + "' is: " + asciiValue);
                        break;

                    case 6:
                        // Exit
                        System.out.println("Exiting...");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter the correct data type.");
                scanner.next(); // Clear the invalid input
            }
        }
    }
}