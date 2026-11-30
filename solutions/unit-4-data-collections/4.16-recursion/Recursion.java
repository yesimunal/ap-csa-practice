public class Recursion {

    public static int power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    public static int sumDigits(int n) {
        if (n < 10) {
            return n;
        }
        return n % 10 + sumDigits(n / 10);
    }

    public static String reverse(String s) {
        if (s.length() <= 1) {
            return s;
        }
        return reverse(s.substring(1)) + s.substring(0, 1);
    }

    public static int countX(String s) {
        if (s.length() == 0) {
            return 0;
        }
        int first = s.substring(0, 1).equals("x") ? 1 : 0;
        return first + countX(s.substring(1));
    }

    public static int sumArray(int[] arr, int start) {
        if (start >= arr.length) {
            return 0;
        }
        return arr[start] + sumArray(arr, start + 1);
    }
}
