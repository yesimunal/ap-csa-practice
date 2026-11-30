import java.util.Arrays;

public class ArrayAlgosTest {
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
        check("isSorted yes", true, ArrayAlgos.isSorted(new int[] {1, 2, 2, 5}));
        check("isSorted no", false, ArrayAlgos.isSorted(new int[] {1, 3, 2}));
        check("isSorted empty", true, ArrayAlgos.isSorted(new int[0]));
        check("hasDuplicates yes", true, ArrayAlgos.hasDuplicates(new int[] {5, 1, 7, 1}));
        check("hasDuplicates no", false, ArrayAlgos.hasDuplicates(new int[] {5, 1, 7}));
        int[] r = {1, 2, 3, 4};
        ArrayAlgos.rotateLeft(r);
        check("rotateLeft", "[2, 3, 4, 1]", Arrays.toString(r));
        check("longestRun", 3, ArrayAlgos.longestRun(new int[] {1, 2, 2, 2, 3, 3}));
        check("longestRun at end", 4, ArrayAlgos.longestRun(new int[] {1, 5, 5, 5, 5}));
        check("longestRun single", 1, ArrayAlgos.longestRun(new int[] {7}));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
