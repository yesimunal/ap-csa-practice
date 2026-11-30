public class TemperatureTest {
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
        close("0 C", 32.0, Temperature.celsiusToFahrenheit(0));
        close("100 C", 212.0, Temperature.celsiusToFahrenheit(100));
        close("37 C", 98.6, Temperature.celsiusToFahrenheit(37));
        check("rounded 21 C", 70, Temperature.roundedFahrenheit(21));
        check("rounded 22 C", 72, Temperature.roundedFahrenheit(22));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
