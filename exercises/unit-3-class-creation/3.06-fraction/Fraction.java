public class Fraction {

    // TODO

    /** Precondition: den != 0 */
    public Fraction(int num, int den) {
        // TODO
    }

    public int getNumerator() {
        // TODO
        return 0;
    }

    public int getDenominator() {
        // TODO
        return 1;
    }

    public Fraction multiply(Fraction other) {
        // TODO
        return null;
    }

    public Fraction add(Fraction other) {
        // TODO
        return null;
    }

    public String toString() {
        // TODO
        return "";
    }

    /** Given helper: greatest common divisor. Returns 1 when both are 0. */
    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a == 0 ? 1 : a;
    }
}
