import java.util.ArrayList;

public class WeatherLogTest {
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
        double[] temps = {18.0, 25.5, 26.0, 19.0, 27.0, 28.5, 30.0, 22.0};
        ArrayList<Reading> list = new ArrayList<Reading>();
        for (int i = 0; i < temps.length; i++) {
            list.add(new Reading(i + 1, temps[i]));
        }
        WeatherLog log = new WeatherLog(list);
        check("threshold 24", 3, log.longestWarmStreak(24.0));
        check("threshold 20 (streak at end)", 4, log.longestWarmStreak(20.0));
        check("threshold 35", 0, log.longestWarmStreak(35.0));
        check("equal is not greater", 0, log.longestWarmStreak(30.0));
        check("all above", 8, log.longestWarmStreak(0.0));
        check("empty log", 0, new WeatherLog(new ArrayList<Reading>()).longestWarmStreak(10.0));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
