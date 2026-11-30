public class StringPracticeTest {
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
        check("initials", "AL", StringPractice.initials("ada", "Lovelace"));
        check("middleChar java", "a", StringPractice.middleChar("java"));
        check("middleChar code", "o", StringPractice.middleChar("code"));
        check("middleChar hello", "l", StringPractice.middleChar("hello"));
        check("swapHalves abcdef", "defabc", StringPractice.swapHalves("abcdef"));
        check("swapHalves abcde", "cdeab", StringPractice.swapHalves("abcde"));
        check("containsIgnoreCase yes", true, StringPractice.containsIgnoreCase("Hello World", "WORLD"));
        check("containsIgnoreCase no", false, StringPractice.containsIgnoreCase("Hello", "bye"));
        check("comesFirst", "apple", StringPractice.comesFirst("banana", "apple"));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
