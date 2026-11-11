// Demonstrates classes objects with a Rectangle Area example.
public class RectangleArea {
    private final double width;
    private final double height;
    RectangleArea(double width, double height) {
        this.width = width;
        this.height = height;
    }
    double area() {
        return width * height;
    }
    public static void main(String[] args) {
        RectangleArea rectangle = new RectangleArea(4, 6);
        System.out.println("Area: " + rectangle.area());
    }
}
