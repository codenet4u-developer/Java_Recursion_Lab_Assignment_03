 // Calculate x^y recursively, taking base and exponent from user.
 import java.util.Scanner;

public class task03{

    // Recursive method to calculate power
    public static double power(int base, int exp) {
        if (exp == 0) { // Base case: anything^0 = 1
            return 1;
        } else if (exp > 0) { // Positive exponent
            return base * power(base, exp - 1);
        } else { // Negative exponent
            return 1.0 / power(base, -exp); // Convert negative exponent to positive
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the base: ");
        int base = sc.nextInt();

        System.out.print("Enter the exponent: ");
        int exp = sc.nextInt();

        double result = power(base, exp);

        System.out.println(base + " raised to the power " + exp + " is: " + result);

        sc.close();
    }
}
