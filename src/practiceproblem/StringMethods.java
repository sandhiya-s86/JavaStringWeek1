import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your full name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter your favorite programming language: ");
        String language = sc.nextLine();

        System.out.print("Enter a sentence about your programming experience: ");
        String sentence = sc.nextLine();

        String firstName = "";
        String lastName = "";

        int spaceIndex = fullName.indexOf(" ");
        if (spaceIndex != -1) {
            firstName = fullName.substring(0, spaceIndex);
            lastName = fullName.substring(spaceIndex + 1);
        } else {
            firstName = fullName;
        }

        int charCount = 0;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) != ' ') {
                charCount++;
            }
        }

        String langUpper = language.toUpperCase();

        System.out.println("\n--- Summary ---");
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Favorite Language: " + langUpper);
        System.out.println("Sentence Character Count (no spaces): " + charCount);

        sc.close();
    }
}
