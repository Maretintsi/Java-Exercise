public class MethodExamples {

    public static void main(String[] args) {
        int num1 = 17;
        int num2 = 24;
        int num3 = 121;
        String str = "hello";

        // Check if a number is prime
        System.out.println(num1 + " is prime? " + isPrime(num1));
        System.out.println(num2 + " is prime? " + isPrime(num2));

        // Factorial of a number
        System.out.println("Factorial of " + num2 + " is " + factorial(num2));

        // GCD of two numbers
        System.out.println("GCD of " + num1 + " and " + num2 + " is " + gcd(num1, num2));

        // Reverse a string
        System.out.println("Reversed \"" + str + "\": " + reverseString(str));

        // Check if a number is palindrome
        System.out.println(num3 + " is palindrome? " + isNumberPalindrome(num3));
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Method to compute factorial of a number
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial not defined for negative numbers");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // Method to find GCD of two numbers
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Method to reverse a string
    public static String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    // Method to check if a number is palindrome
    public static boolean isNumberPalindrome(int n) {
        String s = String.valueOf(n);
        String reversed = new StringBuilder(s).reverse().toString();
        return s.equals(reversed);
    }
}