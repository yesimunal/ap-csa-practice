public class TimeCalcTest {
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
        check("hours(3725)", 1, TimeCalc.hours(3725));
        check("minutes(3725)", 2, TimeCalc.minutes(3725));
        check("seconds(3725)", 5, TimeCalc.seconds(3725));
        check("format(3725)", "1:2:5", TimeCalc.format(3725));
        check("format(59)", "0:0:59", TimeCalc.format(59));
        check("format(86399)", "23:59:59", TimeCalc.format(86399));
        close("average(1, 2, 2)", 5.0 / 3, TimeCalc.average(1, 2, 2));
        close("average(90, 80, 75)", 81.6667, TimeCalc.average(90, 80, 75));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
