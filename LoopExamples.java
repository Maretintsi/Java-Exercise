public class LoopExamples {
    public static void main(String[] args) {
        int number = 5; // Example number for factorial
        int nTerms = 10; // Number of terms for Fibonacci
        int numToReverse = 12345; // Number to reverse

        // 1. Find the factorial of a number
        System.out.println("Factorial of " + number + " is " + factorial(number));

        // 2. Generate Fibonacci series up to n terms
        System.out.println("Fibonacci series up to " + nTerms + " terms:");
        fibonacci(nTerms);

        // 3. Reverse a given number
        System.out.println("Reversed number of " + numToReverse + " is " + reverseNumber(numToReverse));

        // 4. Sum of digits of a number
        System.out.println("Sum of digits of " + numToReverse + " is " + sumOfDigits(numToReverse));

        // 5. Print all prime numbers between 1 and 100
        System.out.println("Prime numbers between 1 and 100:");
        printPrimes(1, 100);
    }

    // Method to find factorial
    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Method to generate Fibonacci series
    public static void fibonacci(int terms) {
        int a = 0, b = 1;
        for (int i = 1; i <= terms; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

    // Method to reverse a number
    public static int reverseNumber(int num) {
        int reversed = 0;
        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return reversed;
    }

    // Method to sum digits of a number
    public static int sumOfDigits(int num) {
        int sum = 0;
        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    // Method to print prime numbers in a range
    public static void printPrimes(int start, int end) {
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Helper method to check prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}