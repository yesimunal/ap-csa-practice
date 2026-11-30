import java.util.ArrayList;
import java.util.Arrays;

public class ListAlgosTest {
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
        ArrayList<String> w = new ArrayList<String>(Arrays.asList("a", "to", "be", "java", "is", "fun"));
        ListAlgos.removeShort(w, 3);
        check("removeShort", "[java, fun]", "" + w);
        ArrayList<String> w2 = new ArrayList<String>(Arrays.asList("x", "y", "code"));
        ListAlgos.removeShort(w2, 2);
        check("removeShort adjacent", "[code]", "" + w2);
        ArrayList<Integer> s = new ArrayList<Integer>(Arrays.asList(1, 4, 9));
        ListAlgos.insertSorted(s, 5);
        check("insertSorted middle", "[1, 4, 5, 9]", "" + s);
        ListAlgos.insertSorted(s, 0);
        ListAlgos.insertSorted(s, 10);
        check("insertSorted ends", "[0, 1, 4, 5, 9, 10]", "" + s);
        ArrayList<String> d = new ArrayList<String>(Arrays.asList("a", "b", "a", "c", "b"));
        check("removeDuplicates", "[a, b, c]", "" + ListAlgos.removeDuplicates(d));
        check("original unchanged", 5, d.size());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
