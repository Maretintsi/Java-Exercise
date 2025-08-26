import java.util.Scanner;

public class ControlStatementsExercises {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Check if a number is even or odd
        System.out.print("Enter a number to check if it is even or odd: ");
        int num = scanner.nextInt();
        if (num % 2 == 0) {
            System.out.println(num + " is Even.");
        } else {
            System.out.println(num + " is Odd.");
        }

        // Find the largest of three numbers using if-else
        System.out.println("\nEnter three numbers to find the largest:");
        System.out.print("First number: ");
        int a = scanner.nextInt();
        System.out.print("Second number: ");
        int b = scanner.nextInt();
        System.out.print("Third number: ");
        int c = scanner.nextInt();

        int largest;
        if (a >= b && a >= c) {
            largest = a;
        } else if (b >= a && b >= c) {
            largest = b;
        } else {
            largest = c;
        }
        System.out.println("The largest number is: " + largest);

        // Check if a year is a leap year
        System.out.print("\nEnter a year to check if it is a leap year: ");
        int year = scanner.nextInt();
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }

        // Write a calculator program using switch-case
        System.out.println("\nCalculator:");
        System.out.println("Select operation:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.print("Enter choice (1-4): ");
        int choice = scanner.nextInt();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Result: " + (num1 + num2));
                break;
            case 2:
                System.out.println("Result: " + (num1 - num2));
                break;
            case 3:
                System.out.println("Result: " + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("Result: " + (num1 / num2));
                } else {
                    System.out.println("Error: Division by zero!");
                }
                break;
            default:
                System.out.println("Invalid choice!");
        }

        // Check if a character is a vowel or consonant
        System.out.print("\nEnter a character to check if it is a vowel or consonant: ");
        char ch = scanner.next().charAt(0);
        ch = Character.toLowerCase(ch);
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("'" + ch + "' is a vowel.");
            } else {
                System.out.println("'" + ch + "' is a consonant.");
            }
        } else {
            System.out.println("Invalid character! Please enter an alphabet letter.");
        }

        scanner.close();
    }
}