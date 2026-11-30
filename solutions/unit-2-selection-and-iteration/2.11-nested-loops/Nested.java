public class Nested {

    public static String triangle(int n) {
        String result = "";
        for (int row = 1; row <= n; row++) {
            for (int col = 0; col < row; col++) {
                result += "*";
            }
            result += "\n";
        }
        return result;
    }

    public static int countEqualPairs(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                if (s.substring(i, i + 1).equals(s.substring(j, j + 1))) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int innerLoopRuns(int n) {
        return n * (n + 1) / 2;
    }
}
