import java.util.Scanner;

public class Casting {

    public static double readAverage(Scanner in) {
        int n = in.nextInt();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += in.nextInt();
        }
        return (double) sum / n;
    }

    public static int roundToInt(double x) {
        if (x >= 0) {
            return (int) (x + 0.5);
        }
        return (int) (x - 0.5);
    }

    public static boolean wrapsAround(int x) {
        return x == Integer.MAX_VALUE;
    }
}
