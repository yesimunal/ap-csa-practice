public class MathPractice {

    public static double hypotenuse(double a, double b) {
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }

    public static double distance(int x1, int y1, int x2, int y2) {
        return hypotenuse(x2 - x1, y2 - y1);
    }

    public static int randomInRange(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static int absDifference(int a, int b) {
        return Math.abs(a - b);
    }
}
