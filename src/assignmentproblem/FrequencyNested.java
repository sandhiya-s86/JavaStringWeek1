import java.util.*;

public class FrequencyNested {
    public static String[] frequency(String s) {
        char[] chars = s.toCharArray();
        int[] freq = new int[chars.length];
        Arrays.fill(freq, -1);
        for (int i = 0; i < chars.length; i++) {
            if (freq[i] == -1) {
                int count = 1;
                for (int j = i + 1; j < chars.length; j++) {
                    if (chars[i] == chars[j]) {
                        count++;
                        freq[j] = 0;
                    }
                }
                freq[i] = count;
            }
        }
        List<String> list = new ArrayList<>();
        for (int i = 0; i < chars.length; i++) {
            if (freq[i] > 0) {
                list.add(chars[i] + " - " + freq[i]);
            }
        }
        return list.toArray(new String[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        String[] result = frequency(text);
        for (String r : result) System.out.println(r);
        sc.close();
    }
}
