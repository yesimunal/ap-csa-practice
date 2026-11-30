public class SeatingChartTest {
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
        String[][] s = {
            {"Ali", null, "Ece", null, null},
            {null, null, null, "Can", "Su"},
            {null, "Ada", null, null, null}
        };
        SeatingChart chart = new SeatingChart(s);
        check("group of 2", 0, chart.findRowForGroup(2));
        check("group of 3", 1, chart.findRowForGroup(3));
        check("group of 4", -1, chart.findRowForGroup(4));
        check("group of 1", 0, chart.findRowForGroup(1));
        String[][] t = {
            {"A", "B", "C"},
            {"D", null, null}
        };
        check("run at end of row", 1, new SeatingChart(t).findRowForGroup(2));
        check("non-adjacent seats don't count", -1, new SeatingChart(new String[][] {{null, "X", null}}).findRowForGroup(2));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
