package labpractice;
import java.util.Scanner;

public class VowelConsonantTable {

    public static String checkChar(char c) {
        c = Character.toLowerCase(c);
        if (c >= 'a' && c <= 'z') {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }

    public static void displayTable(String str) {
        System.out.println("\nCharacter\tType");
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.println(c + "\t\t" + checkChar(c));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        displayTable(input);

        sc.close();
    }
}

