import java.util.ArrayList;

public class ScoreStatsTest {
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
        ArrayList<Integer> list = ScoreStats.toList(new int[] {70, 85, 40, 95, 60});
        check("toList", "[70, 85, 40, 95, 60]", "" + list);
        close("average", 70.0, list == null ? -1 : ScoreStats.average(list));
        check("passing", "[70, 85, 95, 60]", "" + (list == null ? null : ScoreStats.passing(list, 60)));
        check("passing leaves list", 5, list == null ? -1 : list.size());
        ArrayList<Integer> r = ScoreStats.toList(new int[] {1, 2, 1, 3});
        if (r != null) ScoreStats.replaceAll(r, 1, 9);
        check("replaceAll", "[9, 2, 9, 3]", "" + r);

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
