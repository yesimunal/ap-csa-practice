import java.util.Arrays;

public class DivideConquerTest {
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
        int[] s = {1, 3, 5, 7, 9, 11};
        check("binarySearch found", 4, DivideConquer.binarySearch(s, 9, 0, s.length - 1));
        check("binarySearch first", 0, DivideConquer.binarySearch(s, 1, 0, s.length - 1));
        check("binarySearch missing", -1, DivideConquer.binarySearch(s, 4, 0, s.length - 1));
        int[] m = {2, 5, 8, 1, 4, 9};
        DivideConquer.merge(m, 0, 2, 5);
        check("merge halves", "[1, 2, 4, 5, 8, 9]", Arrays.toString(m));
        int[] a = {38, 27, 43, 3, 9, 82, 10};
        DivideConquer.mergeSort(a);
        check("mergeSort", "[3, 9, 10, 27, 38, 43, 82]", Arrays.toString(a));
        int[] one = {5};
        DivideConquer.mergeSort(one);
        check("mergeSort single", "[5]", Arrays.toString(one));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
