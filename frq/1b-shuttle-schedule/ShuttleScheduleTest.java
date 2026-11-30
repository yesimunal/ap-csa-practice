public class ShuttleScheduleTest {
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
        check("toMinutes 00:00", 0, ShuttleSchedule.toMinutes("00:00"));
        check("toMinutes 07:45", 465, ShuttleSchedule.toMinutes("07:45"));
        check("toMinutes 23:59", 1439, ShuttleSchedule.toMinutes("23:59"));
        check("toMinutes 18:05", 1085, ShuttleSchedule.toMinutes("18:05"));
        check("minutesUntil same hour", 15, ShuttleSchedule.minutesUntil("07:30", "07:45"));
        check("minutesUntil equal", 0, ShuttleSchedule.minutesUntil("07:45", "07:45"));
        check("minutesUntil next day", 20, ShuttleSchedule.minutesUntil("23:50", "00:10"));
        check("minutesUntil across hours", 135, ShuttleSchedule.minutesUntil("06:50", "09:05"));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
