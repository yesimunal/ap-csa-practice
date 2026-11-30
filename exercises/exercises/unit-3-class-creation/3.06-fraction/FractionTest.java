public class FractionTest {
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
        Fraction f = new Fraction(6, 8);
        check("simplified numerator", 3, f.getNumerator());
        check("simplified denominator", 4, f.getDenominator());
        check("toString 3/4", "3/4", f.toString());
        check("negative denominator", "-1/2", new Fraction(1, -2).toString());
        check("whole number", "2", new Fraction(4, 2).toString());
        Fraction half = new Fraction(1, 2);
        Fraction prod = f.multiply(half);
        check("multiply", "3/8", "" + prod);
        check("multiply leaves this unchanged", "3/4", f.toString());
        check("multiply returns new object", true, prod != f && prod != half);
        check("add", "5/4", "" + f.add(half));
        check("add to whole", "1", "" + half.add(half));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
