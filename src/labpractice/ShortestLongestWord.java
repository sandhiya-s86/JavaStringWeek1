package labpractice;
import java.util.Scanner;

public class ShortestLongestWord {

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = customSplit(text);

        String shortest = words[0];
        String longest = words[0];

        System.out.println("\nWord\tLength");
        for (String w : words) {
            System.out.println(w + "\t" + findLength(w));
            if (findLength(w) < findLength(shortest)) {
                shortest = w;
            }
            if (findLength(w) > findLength(longest)) {
                longest = w;
            }
        }

        System.out.println("\nShortest Word: " + shortest + " (" + findLength(shortest) + ")");
        System.out.println("Longest Word: " + longest + " (" + findLength(longest) + ")");
        sc.close();
    }
}
