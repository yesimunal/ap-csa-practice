public class DigitSumTest {
    static int failures = 0;

    static void check(String name, Object expected, Object actual) {
        if (expected == null ? actual == null : expected.equals(actual)) {
            System.out.println("PASS  " + name);
        } else {
            System.out.println("FAIL  " + name + "   expected: " + expected + "   got: " + actual);
            failures++;
        }
    }

    static void close(String name, double expected, double actual) {
        check(name, true, Math.abs(expected - actual) < 0.001);
        if (Math.abs(expected - actual) >= 0.001) {
            System.out.println("      expected about " + expected + " but got " + actual);
        }
    }

    public static void main(String[] args) throws Exception {
        check("digitSum(472)", 13, DigitSum.digitSum(472));
        check("digitSum(0)", 0, DigitSum.digitSum(0));
        check("digitSum(9999)", 36, DigitSum.digitSum(9999));
        check("countEvenDigits(472)", 2, DigitSum.countEvenDigits(472));
        check("countEvenDigits(135)", 0, DigitSum.countEvenDigits(135));
        check("countEvenDigits(0)", 1, DigitSum.countEvenDigits(0));
        check("reverseDigits(1230)", 321, DigitSum.reverseDigits(1230));
        check("reverseDigits(7)", 7, DigitSum.reverseDigits(7));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
