package practiceproblem;
import java.util.Scanner;

public class TextProcessor {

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

    public static String cleanInput(String input) {
        input = input.trim().replaceAll("\\s+", " ");
        String[] words = input.toLowerCase().split(" ");
        String cleaned = "";
        for (String w : words) {
            if (findLength(w) > 0) {
                cleaned += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
            }
        }
        return cleaned.trim();
    }

    public static void analyzeText(String text) {
        String[] words = text.split("\\s+");
        int wordCount = words.length;
        int sentenceCount = text.split("[.!?]").length;
        int charCount = text.replace(" ", "").length();

        String longestWord = "";
        for (String w : words) {
            if (findLength(w) > findLength(longestWord)) {
                longestWord = w;
            }
        }

        int[] freq = new int[26];
        text = text.toLowerCase();
        for (int i = 0; i < findLength(text); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                freq[c - 'a']++;
            }
        }

        char mostCommonChar = ' ';
        int maxFreq = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                mostCommonChar = (char) (i + 'a');
            }
        }

        System.out.println("\n--- Text Analysis ---");
        System.out.println("Word Count: " + wordCount);
        System.out.println("Sentence Count: " + sentenceCount);
        System.out.println("Character Count (no spaces): " + charCount);
        System.out.println("Longest Word: " + longestWord);
        System.out.println("Most Common Character: " + mostCommonChar + " (" + maxFreq + " times)");
    }

    public static String[] getWordsSorted(String text) {
        text = text.replaceAll("[^a-zA-Z ]", "");
        String[] words = text.split("\\s+");

        for (int i = 0; i < words.length - 1; i++) {
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].compareToIgnoreCase(words[j]) > 0) {
                    String temp = words[i];
                    words[i] = words[j];
                    words[j] = temp;
                }
            }
        }
        return words;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TEXT PROCESSOR ===");
        System.out.print("Enter a paragraph: ");
        String input = sc.nextLine();

        String cleaned = cleanInput(input);
        System.out.println("\nCleaned Text: " + cleaned);

        analyzeText(cleaned);

        String[] sortedWords = getWordsSorted(cleaned);
        System.out.println("\n--- Words in Alphabetical Order ---");
        for (String w : sortedWords) {
            System.out.println(w);
        }

        System.out.print("\nEnter a word to search: ");
        String search = sc.nextLine().trim();
        boolean found = false;
        for (String w : sortedWords) {
            if (w.equalsIgnoreCase(search)) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "Word found!" : "Word not found.");

        sc.close();
    }
}
