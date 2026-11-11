// Demonstrates classes objects with a Point Distance example.
public class PointDistance {
    private final int x;
    private final int y;
    PointDistance(int x, int y) {
        this.x = x;
        this.y = y;
    }
    double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
    public static void main(String[] args) {
        PointDistance point = new PointDistance(3, 4);
        System.out.println("Distance: " + point.distanceFromOrigin());
    }
}
