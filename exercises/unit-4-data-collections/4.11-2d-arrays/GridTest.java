import java.util.Arrays;

public class GridTest {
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
        int[][] g = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        check("rowSum(1)", 15, Grid.rowSum(g, 1));
        check("colSum(2)", 18, Grid.colSum(g, 2));
        check("count", 2, Grid.count(new int[][] {{1, 0}, {0, 3}}, 0));
        check("diagonalSum", 15, Grid.diagonalSum(g));
        int[][] t = Grid.transpose(new int[][] {{1, 2, 3}, {4, 5, 6}});
        check("transpose", "[[1, 4], [2, 5], [3, 6]]", Arrays.deepToString(t));

        System.out.println(failures == 0 ? "\nAll tests passed!" : "\n" + failures + " test(s) failed.");
        if (failures > 0) {
            System.exit(1);
        }
    }
}
