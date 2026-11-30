import java.util.Arrays;

public class ArrayBasicsTest {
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
        int[] a = {4, 9, 2, 9, 1};
        check("sum", 25, ArrayBasics.sum(a));
        check("sum empty", 0, ArrayBasics.sum(new int[0]));
        check("countAbove 3", 3, ArrayBasics.countAbove(a, 3));
        check("reversed", "[1, 9, 2, 9, 4]", Arrays.toString(ArrayBasics.reversed(a)));
        check("original unchanged", "[4, 9, 2, 9, 1]", Arrays.toString(a));
        check("indexOfMax first", 1, ArrayBasics.indexOfMax(a));
        check("squares(4)", "[1, 4, 9, 16]", Arrays.toString(ArrayBasics.squares(4)));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
