import java.util.ArrayList;
import java.util.Arrays;

public class SearchTest {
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
        int[] a = {8, 3, 5, 3};
        check("linearSearch found", 1, Search.linearSearch(a, 3));
        check("linearSearch missing", -1, Search.linearSearch(a, 7));
        ArrayList<String> names = new ArrayList<String>(Arrays.asList("Ece", "Ali", "Can"));
        check("linearSearch list", 2, Search.linearSearch(names, "Can"));
        check("linearSearch list missing", -1, Search.linearSearch(names, "Zeynep"));
        int[] s = {2, 4, 6, 8, 10, 12, 14};
        check("binarySearch middle", 3, Search.binarySearch(s, 8));
        check("binarySearch first", 0, Search.binarySearch(s, 2));
        check("binarySearch missing", -1, Search.binarySearch(s, 7));
        check("binarySteps middle", 1, Search.binarySteps(s, 8));
        check("binarySteps first", 3, Search.binarySteps(s, 2));
        int[] big = new int[1000];
        for (int i = 0; i < big.length; i++) big[i] = i;
        check("binarySteps 1000 elements <= 10", true, Search.binarySteps(big, 999) <= 10);

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
