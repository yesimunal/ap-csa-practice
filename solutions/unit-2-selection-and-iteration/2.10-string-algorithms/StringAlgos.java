public class StringAlgos {

    public static int countVowels(String s) {
        int count = 0;
        String lower = s.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if ("aeiou".indexOf(lower.substring(i, i + 1)) >= 0) {
                count++;
            }
        }
        return count;
    }

    public static String reverse(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result += s.substring(i, i + 1);
        }
        return result;
    }

    public static boolean isPalindrome(String s) {
        String lower = s.toLowerCase();
        return lower.equals(reverse(lower));
    }

    public static String removeSpaces(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            String ch = s.substring(i, i + 1);
            if (!ch.equals(" ")) {
                result += ch;
            }
        }
        return result;
    }

    public static int countOccurrences(String s, String word) {
        int count = 0;
        for (int i = 0; i + word.length() <= s.length(); i++) {
            if (s.substring(i, i + word.length()).equals(word)) {
                count++;
            }
        }
        return count;
    }
}
