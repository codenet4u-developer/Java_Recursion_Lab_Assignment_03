// Reverse a string recursively without using built-in reverse functions.
import java.util.Scanner;

public class task07 {

    // Recursive method to reverse string
    public static String reverse(String str) {
        // Base case: empty string or length 1
        if (str.isEmpty() || str.length() == 1) {
            return str;
        }

        // First character
        char firstChar = str.charAt(0);
        // Remaining string
        String remainingStr = str.substring(1);

        // Recursive call + append first char at end
        return reverse(remainingStr) + firstChar;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String inputStr = sc.nextLine(); // take full line input

        String reversedStr = reverse(inputStr); // call recursive function

        System.out.println("Reversed string: " + reversedStr);

        sc.close();
    }
}
