//Generate first N Fibonacci terms using recursion and display them.  
import java.util.Scanner;

public class task04 {

    // Recursive method to calculate Fibonacci number
    public static int fibonacci(int n) {

        // Base cases
        if (n == 0) {
            return 0;
        } 
        else if (n == 1) {
            return 1;
        }

        // Recursive case
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        // Validation
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
        } 
        else {
            System.out.println("Fibonacci Series:");

            for (int i = 0; i < n; i++) {
                System.out.print(fibonacci(i) + " ");
            }
        }

        sc.close();
    }
} 
