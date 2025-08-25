package labpractice;
import java.util.Scanner;

public class StringLength {

    public static int findLength(String str) {
        int count = 0;
        while (true) {
            try {
                str.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.next();

        int customLength = findLength(input);
        int builtinLength = input.length();

        System.out.println("\n--- Results ---");
        System.out.println("Calculated length (custom method): " + customLength);
        System.out.println("Calculated length (built-in method): " + builtinLength);

        sc.close();
    }
}
