public class WordGameTest {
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
        check("scoreWord cat", 5, WordGame.scoreWord("cat"));
        check("scoreWord queue", 6, WordGame.scoreWord("queue"));
        check("scoreWord rhythms", 19, WordGame.scoreWord("rhythms"));
        check("scoreWord a", 1, WordGame.scoreWord("a"));
        check("scoreWord sixsix (6 letters, no bonus)", 10, WordGame.scoreWord("sixsix"));
        check("countHighScoring the cat sat", 3, WordGame.countHighScoring("the cat sat", 5));
        check("countHighScoring a big elephant", 1, WordGame.countHighScoring("a big elephant", 6));
        check("countHighScoring one word", 0, WordGame.countHighScoring("hello", 100));
        check("countHighScoring last word counts", 1, WordGame.countHighScoring("a a rhythms", 10));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
