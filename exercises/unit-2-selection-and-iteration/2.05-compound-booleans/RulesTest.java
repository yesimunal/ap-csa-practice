public class RulesTest {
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
        check("canRide 150 alone", true, Rules.canRide(150, false));
        check("canRide 130 with adult", true, Rules.canRide(130, true));
        check("canRide 130 alone", false, Rules.canRide(130, false));
        check("canRide 110 with adult", false, Rules.canRide(110, true));
        check("inRange edge", true, Rules.inRange(10, 1, 10));
        check("inRange outside", false, Rules.inRange(11, 1, 10));
        check("outOfRange", true, Rules.outOfRange(0, 1, 10));
        check("outOfRange inside", false, Rules.outOfRange(5, 1, 10));
        check("safeDivides(10, 5)", true, Rules.safeDivides(10, 5));
        check("safeDivides(10, 3)", false, Rules.safeDivides(10, 3));
        check("safeDivides(10, 0) no crash", false, Rules.safeDivides(10, 0));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
