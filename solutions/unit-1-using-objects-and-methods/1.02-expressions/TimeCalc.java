public class TimeCalc {

    public static int hours(int totalSeconds) {
        return totalSeconds / 3600;
    }

    public static int minutes(int totalSeconds) {
        return totalSeconds % 3600 / 60;
    }

    public static int seconds(int totalSeconds) {
        return totalSeconds % 60;
    }

    public static String format(int totalSeconds) {
        return hours(totalSeconds) + ":" + minutes(totalSeconds) + ":" + seconds(totalSeconds);
    }

    public static double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }
}
