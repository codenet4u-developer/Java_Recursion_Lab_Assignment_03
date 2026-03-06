// Check if a number is a palindrome using recursion by reversing it.
import java.util.Scanner;

public class task06{

    // Recursive method to reverse number
    public static int reverse_Palindrome_Number(int n, int rev) {
        if (n == 0) { // base case
            return rev;
        }
        int lastDigit = n % 10;
        return reverse_Palindrome_Number(n / 10, rev * 10 + lastDigit);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reversedNum = reverse_Palindrome_Number(num, 0);
        if (num == reversedNum) {
            System.out.println(num + " is a Palindrome");
        } else {
            System.out.println(num + " is not a Palindrome");
        }
       sc.close();
    }
}
