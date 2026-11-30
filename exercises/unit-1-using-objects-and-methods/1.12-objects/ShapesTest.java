public class ShapesTest {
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
        Rectangle sq = Shapes.makeSquare(4);
        check("makeSquare not null", true, sq != null);
        check("makeSquare area", 16, sq == null ? -1 : sq.getArea());
        check("totalArea", 26, Shapes.totalArea(new Rectangle(2, 5), new Rectangle(4, 4)));
        check("isSquare 3x3", true, Shapes.isSquare(new Rectangle(3, 3)));
        check("isSquare 3x4", false, Shapes.isSquare(new Rectangle(3, 4)));
        check("safeArea(null)", 0, Shapes.safeArea(null));
        check("safeArea 2x3", 6, Shapes.safeArea(new Rectangle(2, 3)));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
