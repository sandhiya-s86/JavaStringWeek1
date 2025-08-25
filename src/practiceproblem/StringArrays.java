package practiceproblem;

public class StringArrays {

    public static String findLongestName(String[] names) {
        String longest = names[0];
        for (int i = 1; i < names.length; i++) {
            if (names[i].length() > longest.length()) {
                longest = names[i];
            }
        }
        return longest;
    }

    public static int countNamesStartingWith(String[] names, char letter) {
        int count = 0;
        for (int i = 0; i < names.length; i++) {
            String name = names[i];
            if (name.length() > 0) {
                char first = name.charAt(0);
                if (first == letter || first == Character.toUpperCase(letter) || first == Character.toLowerCase(letter)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static String[] formatNames(String[] names) {
        String[] formatted = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            int spaceIndex = names[i].indexOf(" ");
            if (spaceIndex != -1) {
                String first = names[i].substring(0, spaceIndex);
                String last = names[i].substring(spaceIndex + 1);
                formatted[i] = last + ", " + first;
            } else {
                formatted[i] = names[i];
            }
        }
        return formatted;
    }

    public static void main(String[] args) {
        String[] students = {"John Smith", "Alice Johnson", "Bob Brown", "Carol Davis", "David Wilson"};

        System.out.println("Longest Name: " + findLongestName(students));
        System.out.println("Names starting with 'A': " + countNamesStartingWith(students, 'A'));

        String[] formattedNames = formatNames(students);
        System.out.println("Formatted Names:");
        for (int i = 0; i < formattedNames.length; i++) {
            System.out.println(formattedNames[i]);
        }
    }
}
