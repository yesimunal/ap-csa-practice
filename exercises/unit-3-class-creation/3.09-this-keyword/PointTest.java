public class PointTest {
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
        Point p = new Point(3, 4);
        check("getX", 3, p.getX());
        check("getY", 4, p.getY());
        close("distanceTo origin", 5.0, p.distanceTo(new Point(0, 0)));
        Point q = p.translated(1, -1);
        check("translated x", 4, q == null ? -99 : q.getX());
        check("translated y", 3, q == null ? -99 : q.getY());
        check("translated leaves p", 3, p.getX());
        check("isCloserThan", true, p.isCloserThan(new Point(3, 5), new Point(0, 0)));
        Point near = new Point(1, 1);
        check("closerOf returns p", true, p.closerOf(near) == near);
        check("closerOf returns this", true, near.closerOf(p) == near);

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
