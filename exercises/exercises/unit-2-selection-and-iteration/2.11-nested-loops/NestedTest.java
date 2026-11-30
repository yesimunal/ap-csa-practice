public class NestedTest {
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
        check("triangle(3)", "*\n**\n***\n", Nested.triangle(3));
        check("triangle(0)", "", Nested.triangle(0));
        check("countEqualPairs abca", 1, Nested.countEqualPairs("abca"));
        check("countEqualPairs aaa", 3, Nested.countEqualPairs("aaa"));
        check("countEqualPairs abc", 0, Nested.countEqualPairs("abc"));
        check("innerLoopRuns(4)", 10, Nested.innerLoopRuns(4));
        check("innerLoopRuns(100)", 5050, Nested.innerLoopRuns(100));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
