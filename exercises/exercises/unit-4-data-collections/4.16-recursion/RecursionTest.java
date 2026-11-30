public class RecursionTest {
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
        check("power(2, 10)", 1024, Recursion.power(2, 10));
        check("power(5, 0)", 1, Recursion.power(5, 0));
        check("sumDigits(472)", 13, Recursion.sumDigits(472));
        check("reverse", "avaj", Recursion.reverse("java"));
        check("reverse empty", "", Recursion.reverse(""));
        check("countX", 3, Recursion.countX("xaxbx"));
        check("countX none", 0, Recursion.countX("abc"));
        check("sumArray", 10, Recursion.sumArray(new int[] {1, 2, 3, 4}, 0));
        check("sumArray from 2", 7, Recursion.sumArray(new int[] {1, 2, 3, 4}, 2));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
