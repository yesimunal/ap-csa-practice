public class MathPracticeTest {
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
        close("hypotenuse(3, 4)", 5.0, MathPractice.hypotenuse(3, 4));
        close("distance (1,1)-(4,5)", 5.0, MathPractice.distance(1, 1, 4, 5));
        check("absDifference(3, 10)", 7, MathPractice.absDifference(3, 10));
        boolean inRange = true, sawMin = false, sawMax = false;
        for (int i = 0; i < 2000; i++) {
            int r = MathPractice.randomInRange(5, 8);
            if (r < 5 || r > 8) inRange = false;
            if (r == 5) sawMin = true;
            if (r == 8) sawMax = true;
        }
        check("random always in 5..8", true, inRange);
        check("random reaches 5 and 8", true, sawMin && sawMax);

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
