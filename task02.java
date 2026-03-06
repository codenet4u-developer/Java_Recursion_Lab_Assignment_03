//Compute factorial of a number recursively with correct base case.
import java.util.Scanner;

public class task02{

    // Method to calculate factorial using recursion
    public static long factorial(int n) {
        if (n == 0 || n == 1) { // Base case
            return 1;
        } else {
            return n * factorial(n - 1); // Recursive call
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers!");
        } else {
            long result = factorial(n);
            System.out.println("Factorial of " + n + " is: " + result);
        }

        sc.close();
    }
}