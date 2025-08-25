import java.util.*;

public class UniqueCharacters {
    public static int getLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (Exception e) { }
        return count;
    }

    public static char[] uniqueChars(String s) {
        int len = getLength(s);
        char[] temp = new char[len];
        int index = 0;
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            boolean unique = true;
            for (int j = 0; j < i; j++) {
                if (s.charAt(j) == c) {
                    unique = false;
                    break;
                }
            }
            if (unique) temp[index++] = c;
        }
        return Arrays.copyOf(temp, index);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        char[] uniques = uniqueChars(text);
        System.out.println("Unique characters: " + Arrays.toString(uniques));
        sc.close();
    }
}
