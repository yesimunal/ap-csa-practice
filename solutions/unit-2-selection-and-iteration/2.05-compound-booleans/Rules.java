public class Rules {

    public static boolean canRide(int heightCm, boolean withAdult) {
        return heightCm > 140 || (heightCm >= 120 && withAdult);
    }

    public static boolean inRange(int x, int low, int high) {
        return x >= low && x <= high;
    }

    public static boolean outOfRange(int x, int low, int high) {
        return !inRange(x, low, high); // De Morgan: x < low || x > high
    }

    public static boolean safeDivides(int a, int b) {
        return b != 0 && a % b == 0;
    }
}
