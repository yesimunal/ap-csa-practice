public class ElevationMapTest {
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
        int[][] h = {
            {1, 2, 1, 5},
            {3, 9, 2, 4},
            {1, 2, 8, 3}
        };
        ElevationMap m = new ElevationMap(h);
        check("isPeak(1, 1)", true, m.isPeak(1, 1));
        check("isPeak(0, 3) corner", true, m.isPeak(0, 3));
        check("isPeak(0, 1)", false, m.isPeak(0, 1));
        check("isPeak(1, 0)", false, m.isPeak(1, 0));
        check("isPeak(2, 2)", true, m.isPeak(2, 2));
        check("countPeaks", 3, m.countPeaks());
        ElevationMap flat = new ElevationMap(new int[][] {{4, 4}, {4, 4}});
        check("equal heights are not peaks", 0, flat.countPeaks());
        check("single cell is a peak", 1, new ElevationMap(new int[][] {{7}}).countPeaks());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
