// Demonstrates constructors with a Immutable Point example.
public class ImmutablePoint {
    private final int x;
    private final int y;
    ImmutablePoint(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public static void main(String[] args) {
        ImmutablePoint point = new ImmutablePoint(3, 5);
        System.out.println("(" + point.x + ", " + point.y + ")");
    }
}
