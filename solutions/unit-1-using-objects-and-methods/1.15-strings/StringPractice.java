public class StringPractice {

    public static String initials(String first, String last) {
        return (first.substring(0, 1) + last.substring(0, 1)).toUpperCase();
    }

    public static String middleChar(String s) {
        int mid = (s.length() - 1) / 2;
        return s.substring(mid, mid + 1);
    }

    public static String swapHalves(String s) {
        int half = s.length() / 2;
        return s.substring(half) + s.substring(0, half);
    }

    public static boolean containsIgnoreCase(String s, String target) {
        return s.toLowerCase().indexOf(target.toLowerCase()) >= 0;
    }

    public static String comesFirst(String a, String b) {
        if (a.compareTo(b) <= 0) {
            return a;
        }
        return b;
    }
}
