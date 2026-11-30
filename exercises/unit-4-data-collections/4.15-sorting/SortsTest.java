import java.util.ArrayList;
import java.util.Arrays;

public class SortsTest {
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
        int[] a = {5, 2, 9, 1, 5, 6};
        Sorts.selectionSort(a);
        check("selectionSort", "[1, 2, 5, 5, 6, 9]", Arrays.toString(a));
        int[] b = {5, 2, 9, 1, 5, 6};
        Sorts.insertionSort(b);
        check("insertionSort", "[1, 2, 5, 5, 6, 9]", Arrays.toString(b));
        int[] c = {4, 3, 2, 1};
        Sorts.selectionPass(c, 1);
        check("selectionPass 1", "[1, 3, 2, 4]", Arrays.toString(c));
        int[] d = {};
        Sorts.insertionSort(d);
        check("insertionSort empty", "[]", Arrays.toString(d));
        ArrayList<String> names = new ArrayList<String>(Arrays.asList("Mert", "Ada", "Zeynep", "Can"));
        Sorts.insertionSort(names);
        check("insertionSort list", "[Ada, Can, Mert, Zeynep]", "" + names);

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
