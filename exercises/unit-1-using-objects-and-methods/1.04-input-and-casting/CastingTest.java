import java.util.Scanner;

public class CastingTest {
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
        close("readAverage 3 values", 5.0, Casting.readAverage(new Scanner("3 4 5 6")));
        close("readAverage not truncated", 2.5, Casting.readAverage(new Scanner("2 2 3")));
        check("roundToInt(2.5)", 3, Casting.roundToInt(2.5));
        check("roundToInt(2.49)", 2, Casting.roundToInt(2.49));
        check("roundToInt(-2.5)", -3, Casting.roundToInt(-2.5));
        check("wrapsAround(MAX_VALUE)", true, Casting.wrapsAround(Integer.MAX_VALUE));
        check("wrapsAround(5)", false, Casting.wrapsAround(5));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
