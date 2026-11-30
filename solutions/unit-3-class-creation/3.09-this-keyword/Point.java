public class Point {

    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double distanceTo(Point other) {
        int dx = this.x - other.x;
        int dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Point translated(int dx, int dy) {
        return new Point(x + dx, y + dy);
    }

    public boolean isCloserThan(Point a, Point b) {
        return this.distanceTo(a) < this.distanceTo(b);
    }

    public Point closerOf(Point p) {
        Point origin = new Point(0, 0);
        if (origin.distanceTo(p) < origin.distanceTo(this)) {
            return p;
        }
        return this;
    }
}
