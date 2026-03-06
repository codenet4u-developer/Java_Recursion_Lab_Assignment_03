//Calculate sum of first N natural numbers using recursion.
import java.util.Scanner;

public class task01 {

    public static int sum_of_naturalNumber(int n) {
        if (n == 1) {
            return 1;   // base case
        } else {
            return n + sum_of_naturalNumber(n - 1);   // recursive case
        }
    }

    // main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number:");
        int n = sc.nextInt();

        int result = sum_of_naturalNumber(n);

        System.out.println("Sum of first " + n + " natural numbers is " + result);
    }
}