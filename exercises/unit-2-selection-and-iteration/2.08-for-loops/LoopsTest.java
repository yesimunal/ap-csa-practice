public class LoopsTest {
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
        check("sumOfMultiples(10, 3)", 18, Loops.sumOfMultiples(10, 3));
        check("sumOfMultiples(2, 5)", 0, Loops.sumOfMultiples(2, 5));
        check("factorial(0)", 1L, Loops.factorial(0));
        check("factorial(5)", 120L, Loops.factorial(5));
        check("factorial(15)", 1307674368000L, Loops.factorial(15));
        check("isPrime(1)", false, Loops.isPrime(1));
        check("isPrime(2)", true, Loops.isPrime(2));
        check("isPrime(49)", false, Loops.isPrime(49));
        check("isPrime(97)", true, Loops.isPrime(97));
        check("countPrimes(30)", 10, Loops.countPrimes(30));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
