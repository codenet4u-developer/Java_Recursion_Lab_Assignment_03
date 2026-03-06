//Reverse a number using recursion without loops.  
import java.util.Scanner;

public class task05 {

    // Recursive method to print number in reverse
    public static void reverseNumber(int n) {
        // Base case: if number becomes 0, stop recursion
        if (n == 0) {
            return;
        }

        int lastDigit = n % 10;           // Extract last digit
        System.out.print(lastDigit);      // Print last digit

        reverseNumber(n / 10);            // Recursive call for remaining number
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to reverse: ");
        int n = sc.nextInt();

        System.out.print("Reversed number: ");
        reverseNumber(n);                 // Call recursive method

        sc.close();
    }
}