public class StringAlgosTest {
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
        check("countVowels", 5, StringAlgos.countVowels("Education"));
        check("countVowels none", 0, StringAlgos.countVowels("rhythm"));
        check("reverse", "avaj", StringAlgos.reverse("java"));
        check("reverse empty", "", StringAlgos.reverse(""));
        check("isPalindrome Level", true, StringAlgos.isPalindrome("Level"));
        check("isPalindrome java", false, StringAlgos.isPalindrome("java"));
        check("removeSpaces", "abc", StringAlgos.removeSpaces("a b  c"));
        check("countOccurrences banana/ana", 2, StringAlgos.countOccurrences("banana", "ana"));
        check("countOccurrences none", 0, StringAlgos.countOccurrences("abc", "x"));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
