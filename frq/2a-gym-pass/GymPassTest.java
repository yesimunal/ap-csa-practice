public class GymPassTest {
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
        GymPass p = new GymPass("Ada", 2);
        check("first checkIn", true, p.checkIn());
        check("second checkIn", true, p.checkIn());
        check("third checkIn fails", false, p.checkIn());
        check("remaining after fail", 0, p.getRemaining());
        check("total check-ins", 2, p.getTotalCheckIns());
        p.addVisits(5);
        check("remaining after addVisits", 5, p.getRemaining());
        check("toString", "Ada: 5", p.toString());
        GymPass q = new GymPass("Can", 0);
        check("empty pass checkIn", false, q.checkIn());
        check("separate objects", 2, p.getTotalCheckIns());

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
