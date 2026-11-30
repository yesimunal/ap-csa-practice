public class Shapes {

    public static Rectangle makeSquare(int side) {
        return new Rectangle(side, side);
    }

    public static int totalArea(Rectangle a, Rectangle b) {
        return a.getArea() + b.getArea();
    }

    public static boolean isSquare(Rectangle r) {
        return r.getWidth() == r.getHeight();
    }

    public static int safeArea(Rectangle r) {
        if (r == null) {
            return 0;
        }
        return r.getArea();
    }
}
