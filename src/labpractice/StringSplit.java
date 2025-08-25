package labpractice;
import java.util.Scanner;

public class StringSplit {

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

    public static String[] customSplit(String str) {
        int len = findLength(str);
        String temp = "";
        int wordCount = 1;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }
        String[] words = new String[wordCount];
        int index = 0;
        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            if (c != ' ') {
                temp += c;
            } else {
                words[index++] = temp;
                temp = "";
            }
        }
        words[index] = temp;
        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] customWords = customSplit(text);
        String[] builtInWords = text.split(" ");

        System.out.println("\n--- Custom Split Result ---");
        for (String word : customWords) {
            System.out.println(word);
        }

        System.out.println("\n--- Built-in Split Result ---");
        for (String word : builtInWords) {
            System.out.println(word);
        }

        System.out.println("\nComparison Result: " + compareArrays(customWords, builtInWords));
        sc.close();
    }
}
