public class DecisionsTest {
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
        check("letterGrade(95)", "A", Decisions.letterGrade(95));
        check("letterGrade(80)", "B", Decisions.letterGrade(80));
        check("letterGrade(79)", "C", Decisions.letterGrade(79));
        check("letterGrade(60)", "D", Decisions.letterGrade(60));
        check("letterGrade(12)", "F", Decisions.letterGrade(12));
        check("isLeapYear(2024)", true, Decisions.isLeapYear(2024));
        check("isLeapYear(2026)", false, Decisions.isLeapYear(2026));
        check("isLeapYear(1900)", false, Decisions.isLeapYear(1900));
        check("isLeapYear(2000)", true, Decisions.isLeapYear(2000));
        check("maxOfThree(3, 9, 5)", 9, Decisions.maxOfThree(3, 9, 5));
        check("maxOfThree(-1, -7, -2)", -1, Decisions.maxOfThree(-1, -7, -2));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
